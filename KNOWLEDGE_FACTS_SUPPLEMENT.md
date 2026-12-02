# Knowledge-bank supplement — release verification

The legacy `content-bank.js` remains unchanged because it is protected by the regression-safety check. Its de-duplicated knowledge bank contains 996 entries. Four separately sourced, unique facts are appended at runtime by `knowledge-facts-supplement.js`, bringing the release knowledge bank to exactly 1,000 entries.

| Subject | Added fact | Source |
|---|---|---|
| Science | Earth's axis is tilted about 23.4 degrees relative to the plane of its orbit. | NASA — https://science.nasa.gov/earth/facts/ |
| Science | Earth's axial tilt causes the seasons. | NASA — https://science.nasa.gov/earth/facts/ |
| Geography | The mantle lies beneath Earth's crust and is a hot, dense rock layer. | USGS — https://pubs.usgs.gov/gip/dynamic/inside.html |
| Science | Insulin is secreted by pancreatic beta cells. | NCBI Bookshelf — https://www.ncbi.nlm.nih.gov/books/NBK30/ |

The supplement rejects a missing base bank and fails if it cannot add all four unique facts. The release content validator loads the supplement in both its standalone and full-runtime test contexts. The release UI smoke check also verifies that the app loads the supplement script.

The existing 2,542-question locked Job Preparation master, 300-question Math master, and protected legacy content bank are not edited by this change.
