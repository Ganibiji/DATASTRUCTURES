DSA IN JAVA - OFFLINE COURSE NOTES PORTAL
=========================================

HOW TO OPEN
  Double-click index.html (Chrome or Edge). No server, no internet, no install.
  Your progress, bookmarks and "recently viewed" are saved in the browser
  (localStorage, key "dsa-java-notes-v1"). They stay on this computer/browser.

WHAT IS INSIDE
  index.html                    the portal
  css/styles.css                styles (white theme, blue accent, print rules)
  js/app.js                     topic rendering, code highlighter, lightbox, copy button
  js/navigation.js              sidebar tree, progress, bookmarks, recent
  js/search.js                  global search + in-topic search
  data/course-content.js        all content (loaded by index.html)
  data/course-content.json      the same content as plain JSON
  assets/screenshots/           your original screenshots, byte-for-byte unmodified
  code/<topic>/*.java           the Java examples that were ADDED (compiled and run)
  source-coverage-report.html   which screenshot went into which topic + flagged items
  tools/build.py                rebuilds the content files (needs Python 3 and a JDK)
  data/src/                     the editable content (chapter JSON files)
  data/outline.json             chapters, topics and the screenshots assigned to each
  data/screenshot-inventory.json  one entry per screenshot

HOW TO READ A TOPIC
  Each topic has the same sections: simple explanation, detailed explanation,
  why it matters, how it works internally, your original screenshots (click to
  zoom / fullscreen), screenshot-by-screenshot explanation, code with a
  line-by-line walkthrough and real program output, use cases, common
  mistakes, best practices, interview Q&A, exercises, summary.

  Labels you will see:
    "From your course"  code transcribed from your screenshots
    "Added example"     code written for this portal, compiled and run for real
    Correction          something in the course that is wrong or incomplete
    Manual review       a screenshot is cropped, covered or hard to read

UPDATING WHEN YOU ADD MORE SCREENSHOTS
  1. Put the new images in assets/screenshots/ with new names (e.g. rec3-013.png).
     Do not edit or rename existing ones.
  2. Add them to data/screenshot-inventory.json.
  3. Add them to the right topic's "screenshots" list in data/outline.json
     (or add a new topic).
  4. Describe them in the topic's "shots" list in data/src/chN.json
     (format: [file-key, caption, explanation, {extras}]).
  5. Run:   python tools/build.py
     The build FAILS if a screenshot in the outline is missing from a topic, or
     appears twice, so nothing is silently dropped. It also recompiles and
     re-runs every Java file in code/ to refresh the shown output.

KNOWN GAPS (see source-coverage-report.html for the full list)
  - Your notes cover Sections 2 and 4 to 19 (19 in part). The syllabus screenshots show 22
    sections (at least 123 lectures).
  - Imported up to 15-BINARY TREE-INTERVIEWQUESTIONS image 124, 16-BINARY SEARCH image 17,
    17-BINARY SEARCH -INTERVIEW QUESTIONS image 118 (all of it at the last scan),
    18-BINARY SEARCH IN 2D ARRAY image 70 (all of it) and 19-LINEARSEARCH_CYCLESORT image 89
    (it was still being written). Section 19 reaches lecture 100 (first missing positive). Later
    screenshots are not in the portal.
  - Section 7 is in progress: lectures 42, 43 and 45 (skip, subsets, permutations) are covered;
    lecture 44 (Part 3) is not in your notes yet. Section 8 (lectures 46-50) is in
    8-BACKTRACKING&MAGEPROBLEMS.docx, screenshots bt-001 to bt-070.
  - RECURSION2.docx is still being written (52 images at last scan). When it grows,
    copy the new images (media/imageN.png -> rec3-0NN.png) and follow the steps above.
  - Some handwritten items are cropped or covered by the video player; these
    are flagged "Manual review" rather than guessed.
