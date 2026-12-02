/* Verified knowledge-bank additions; source URLs are retained with each fact. */
(() => {
  const bank = window.ML_CONTENT;
  if (!bank || !Array.isArray(bank.facts)) throw new Error("Knowledge facts supplement loaded before ML_CONTENT.");
  const normalize = value => String(value ?? "").normalize("NFC").replace(/\\s+/g, " ").trim().toLocaleLowerCase("bn");
  const additions = [
    ["বিজ্ঞান", "পৃথিবীর অক্ষ তার কক্ষপথের সমতলের তুলনায় প্রায় ২৩.৪° হেলে আছে।", "https://science.nasa.gov/earth/facts/"],
    ["বিজ্ঞান", "পৃথিবীর অক্ষের হেলনের কারণে ঋতু পরিবর্তন ঘটে।", "https://science.nasa.gov/earth/facts/"],
    ["ভূগোল", "পৃথিবীর ভূত্বকের নিচে ম্যান্টল স্তর অবস্থিত; এটি ঘন ও উত্তপ্ত শিলার স্তর।", "https://pubs.usgs.gov/gip/dynamic/inside.html"],
    ["বিজ্ঞান", "অগ্ন্যাশয়ের বিটা কোষ থেকে ইনসুলিন নিঃসৃত হয়।", "https://www.ncbi.nlm.nih.gov/books/NBK30/"]
  ];
  const seen = new Set(bank.facts.map(item => normalize(item[0]) + "|" + normalize(item[1])));
  let added = 0;
  for (const item of additions) {
    const key = normalize(item[0]) + "|" + normalize(item[1]);
    if (seen.has(key)) continue;
    bank.facts.push(item);
    seen.add(key);
    added++;
  }
  if (added !== additions.length) throw new Error("Knowledge facts supplement expected 4 new unique facts; added " + added + ".");
  window.ML_KNOWLEDGE_FACTS_SUPPLEMENT = { added, sources: additions.length };
})();
