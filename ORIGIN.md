# Origin of this repository

The XML Schema 1.1 code of Apache Xerces-J was developed in the `xml-schema-1.1-dev` branch of its svn repository, from 2007 (when the branch was copied from trunk) to 2024, in 1194 revisions.

When Apache Xerces-J moved to git, at https://github.com/apache/xerces-j, the history of the svn trunk became its `main` branch, but the content of the svn branch was added with one single commit on top of the `main` of 2024, so its history was lost (see [XERCESJ-1808](https://issues.apache.org/jira/browse/XERCESJ-1808)).

The `main` branch of this repository has been built this way:

1. The history of the svn branch has been imported, with one commit per revision.
   It has been attached to the commit of `main` the svn branch was copied from in 2007 ([e4db8f12f](https://github.com/apache/xerces-j/commit/e4db8f12fde7ae9c640a313fcc1a4bb5f4266b8f)), and the 8 commits made in the git `xml-schema-1.1-dev` branch have been placed on top of it, with these commands:
   ```sh
   # Clone the git repository: its main branch already contains the history of the svn trunk
   git clone https://github.com/apache/xerces-j.git xerces-j
   cd xerces-j

   # Import the svn branch, starting from the revision that created it.
   # --no-follow-parent: do not go back to trunk through the copy, since its history is already in main
   git svn init --prefix=svn/ https://svn.apache.org/repos/asf/xerces/java/branches/xml-schema-1.1-dev
   git svn fetch --no-follow-parent -r 598397:HEAD

   # The commit of main for trunk@597697, the last revision of trunk before the branch was copied from it
   REAL_COMMON_BASE=e4db8f12fde7ae9c640a313fcc1a4bb5f4266b8f
   # The commit that added the whole content of the svn branch to git
   GIT_IMPORT_COMMIT=1034a167ac00e2c42e70db49e19d96cb6d16ab9b
   # The commit for r598397, the first one of the imported history
   SVN_FIRST_COMMIT=$(git rev-list --max-parents=0 svn/git-svn)

   git branch --no-track xml-schema-1.1-dev origin/xml-schema-1.1-dev
   # The svn history starts from main, and the commits made in git come after it
   git replace --graft $SVN_FIRST_COMMIT $REAL_COMMON_BASE
   git replace --graft $GIT_IMPORT_COMMIT svn/git-svn
   # Make the new parents permanent: the hashes change, but content, author, date and message of every commit stay the same
   FILTER_BRANCH_SQUELCH_WARNING=1 git filter-branch -- $REAL_COMMON_BASE..xml-schema-1.1-dev
   git replace -d $SVN_FIRST_COMMIT $GIT_IMPORT_COMMIT
   ```
   The result ([3faf5ecac](https://github.com/xmlschema11/parser/commit/3faf5ecac580cc9b6b1259dfdefea22ad4d6e40e)) has the same files as the git `xml-schema-1.1-dev` branch, and its history is made of the 1194 svn revisions followed by those 8 commits.
2. The `main` branch of Apache Xerces-J has been merged into it twice: as of 2024-04-29 ([b17916e74](https://github.com/apache/xerces-j/commit/b17916e748a9c2477569e680e0803a72e120e3fe), the commit the git branch had been created from) with [794afa752](https://github.com/xmlschema11/parser/commit/794afa752ce40f47cce14f4f088bc0c38ede155a), and as of 2026-11-19 ([d4ce83e2d](https://github.com/apache/xerces-j/commit/d4ce83e2d03bb0f678a6512b80bc515cf53712f2)) with [bb0b3fafd](https://github.com/xmlschema11/parser/commit/bb0b3fafdac0034c9329301112b706d7c90a31f6).
   The messages of those two merge commits tell how the conflicts have been resolved.
3. The XML Schema 1.1 tests have been copied from the `xml-schema-1.1-tests` branch of Apache Xerces-J ([c4710e264](https://github.com/apache/xerces-j/commit/c4710e2641999a6bb7bc14f06267edb2fc1a95b7)) with [81416f0bb](https://github.com/xmlschema11/parser/commit/81416f0bb2bfda44cea5e3e46ea34def3d8e2954).

What came next is in the history of this repository, including the later merges of the `main` branch of Apache Xerces-J.
