#!/bin/bash

# 1. Get current version and date
MAJOR=$(grep "VERSION_MAJOR=" gradle.properties | cut -d'=' -f2)
MINOR=$(grep "VERSION_MINOR=" gradle.properties | cut -d'=' -f2)
PATCH=$(grep "VERSION_PATCH=" gradle.properties | cut -d'=' -f2)
VERSION="$MAJOR.$MINOR.$PATCH"
DATE=$(date +%Y-%m-%d)
CHANGELOG="CHANGELOG.md"

# 2. Get the last tag to know where to start the git log
LAST_TAG=$(git describe --tags --abbrev=0 2>/dev/null)
if [ -z "$LAST_TAG" ]; then
    # If no tags, get the very first commit
    RANGE=$(git rev-list --max-parents=0 HEAD)..HEAD
else
    RANGE="$LAST_TAG..HEAD"
fi

# 3. Extract manual entries from [Unreleased] section (if any)
# This captures everything between ## [Unreleased] and the next ## version
UNRELEASED_CONTENT=$(perl -0777 -ne 'print $1 if /## \[Unreleased\](.*?)(?=\n## \[)/s' "$CHANGELOG")

# 4. Parse Git Log for new entries
GIT_ADDED=""
GIT_FIXED=""
GIT_CHANGED=""

while IFS= read -r line; do
    TYPE=$(echo "$line" | cut -d':' -f1)
    MSG=$(echo "$line" | cut -d':' -f2- | xargs)

    case "$TYPE" in
        feat) GIT_ADDED="$GIT_ADDED\n- $MSG" ;;
        fix)  GIT_FIXED="$GIT_FIXED\n- $MSG" ;;
        refactor|perf) GIT_CHANGED="$GIT_CHANGED\n- $MSG" ;;
    esac
done < <(git log "$RANGE" --oneline --format="%s" | grep -E "^(feat|fix|refactor|perf):")

# 5. Build the new section
NEW_SECTION="## [$VERSION] - $DATE"

# Merge manual Added + Git Added
if [[ ! -z "$GIT_ADDED" ]]; then
    NEW_SECTION="$NEW_SECTION\n### Added$GIT_ADDED"
fi

# Merge manual Fixed + Git Fixed
if [[ ! -z "$GIT_FIXED" ]]; then
    NEW_SECTION="$NEW_SECTION\n### Fixed$GIT_FIXED"
fi

# 6. Update the file
# Clean up [Unreleased] and Insert new section
# We use a temp file to safely handle the multi-line replacement
perl -0777 -i -pe "s/## \[Unreleased\].*?### Removed/## [Unreleased]\n### Added\n### Changed\n### Fixed\n### Removed\n\n$NEW_SECTION/s" "$CHANGELOG"

echo "✅ Success! CHANGELOG.md updated for version $VERSION."
echo "Please review the changes before committing."
