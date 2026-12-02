package com.example.morsecode.componentModel

val commonWordsByLength = mapOf(
    3 to listOf(
        "and", "the", "for", "not", "but", "are", "you", "all", "any", "can",
        "was", "one", "had", "her", "his", "how", "out", "day", "man", "new",
        "now", "who", "get", "let", "say", "too", "see", "ink", "way", "may",
        "use", "why", "off", "old", "own", "top", "try", "big", "bad", "hot",
        "red", "run", "win", "yes", "yet", "key", "air", "sun", "vet", "ask"
    ),
    4 to listOf(
        "this", "that", "with", "from", "have", "will", "your", "just", "know", "like",
        "time", "good", "make", "take", "back", "word", "work", "play", "read", "stop",
        "open", "find", "give", "help", "need", "call", "come", "look", "long", "love",
        "move", "feel", "walk", "talk", "wait", "turn", "list", "four", "five", "best",
        "tree", "game", "mars", "exit", "hope", "stay"
    ),
    5 to listOf(
        "about", "there", "which", "their", "these", "other", "would", "could", "plant", "first",
        "after", "again", "apple", "earth", "happy", "house", "light", "music", "pizza", "radio",
        "storm", "train", "woman", "write", "beach", "clock", "drink", "green", "heart", "money",
        "river", "snake", "table", "chair", "water", "tiger", "world", "youth", "actor", "adapt",
        "child", "enemy", "final", "ghost", "habit", "label", "miles", "ocean", "plane", "queue"
    ),
    6 to listOf(
        "people", "should", "before", "during", "little", "system", "number", "states", "social", "public",
        "called", "second", "always", "school", "united", "family", "figure", "course", "things", "nature",
        "having", "change", "become", "period", "person", "effect", "around", "better", "itself", "almost",
        "action", "father", "making", "though", "others", "reason", "common", "policy", "income", "report",
        "health", "center", "little", "office", "result", "letter", "street", "market", "friend", "window"
    ),
    7 to listOf(
        "between", "through", "because", "however", "without",
        "general", "another", "against", "present", "example",
        "himself", "thought", "country", "history", "process",
        "control", "company", "society", "nothing", "service",
        "further", "subject", "problem", "century", "section",
        "already", "english", "members", "support", "results",
        "special", "similar", "brought", "natural", "account",
        "changes", "studies", "foreign", "working", "surface",
        "program", "systems", "central", "provide", "science",
        "purpose", "england", "current", "believe", "effects"
    ),
    8 to listOf(
        "business", "research", "products", "services", "software",
        "internet", "computer", "shipping", "pictures", "location",
        "personal", "customer", "training", "features", "programs",
        "language", "question", "building", "analysis", "possible",
        "interest", "learning", "delivery", "original", "included",
        "messages", "specific", "director", "planning", "database",
        "official", "district", "calendar", "resource", "document",
        "material", "together", "function", "economic", "projects",
        "included", "received", "magazine", "position", "wireless",
        "purchase", "response", "practice", "remember", "increase"
    ),
    9 to listOf(
        "important", "different", "following", "therefore", "something",
        "education", "necessary", "knowledge", "according", "sometimes",
        "community", "including", "structure", "available", "treatment",
        "character", "president", "countries", "generally", "influence",
        "situation", "described", "difficult", "attention", "different",
        "education", "questions", "committee", "developed", "knowledge",
        "authority", "condition", "beginning", "relations", "published",
        "continued", "direction", "operation", "effective", "resources",
        "certainly", "principle", "materials", "potential", "increased",
        "statement", "financial", "existence", "reference", "presented"
    ),
    10 to listOf(
        "university", "management", "technology", "government", "department",
        "categories", "conditions", "experience", "activities", "additional",
        "literature", "california", "discussion", "collection", "conference",
        "individual", "everything", "production", "commercial", "newsletter",
        "registered", "protection", "employment", "directions", "electronic",
        "particular", "facilities", "statistics", "investment", "industrial",
        "associated", "foundation", "population", "navigation", "operations",
        "understand", "connection", "properties", "assessment", "especially",
        "considered", "enterprise", "processing", "resolution", "components",
        "assistance", "disclaimer", "membership", "background", "difference",
        "television", "interested", "throughout", "associates", "businesses",
        "restaurant", "procedures", "themselves", "evaluation", "references"
    )
)


val wordLength = 5
val randomWord = commonWordsByLength[wordLength]?.random()

