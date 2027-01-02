package com.example.data.content

import com.example.data.SubjectId
import com.example.data.VideoTopicItem

object VideoLibraryData {

    val allVideos: List<VideoTopicItem> = listOf(
        // Mathematics & Math Halwa
        VideoTopicItem("v_m1", SubjectId.MATH, "Number Systems — Complete One-Shot", "Magnet Brains / Physics Wallah", "Hinglish", "One-Shot", "Class 9 Maths Chapter 1 Number Systems one shot Hindi"),
        VideoTopicItem("v_m2", SubjectId.MATH, "Polynomials & All 8 Identities Trick", "Dear Sir / PW Foundation", "Hinglish", "Full Ch", "Class 9 Maths Chapter 2 Polynomials identities easy trick Hindi"),
        VideoTopicItem("v_m3", SubjectId.MATH, "Coordinate Geometry (Bilkul Aasan)", "Magnet Brains / Vedantu 9&10", "Hindi/En", "45 min", "Class 9 Maths Chapter 3 Coordinate Geometry full explanation Hindi"),
        VideoTopicItem("v_m4", SubjectId.MATH, "Linear Equations in Two Variables", "PW Foundation / Green Board", "Hinglish", "One-Shot", "Class 9 Maths Chapter 4 Linear Equations one shot Hindi"),
        VideoTopicItem("v_m5", SubjectId.MATH, "Lines & Angles (Z-F-C Angle Rules)", "Green Board / Dear Sir", "Hinglish", "One-Shot", "Class 9 Maths Chapter 6 Lines and Angles easy trick Hindi"),
        VideoTopicItem("v_m6", SubjectId.MATH, "Triangles Congruence Proofs Made Easy", "PW Foundation / MKR Class 9", "Hinglish", "One-Shot", "Class 9 Maths Chapter 7 Triangles congruence rules Hindi"),
        VideoTopicItem("v_m7", SubjectId.MATH, "Circles — Top Theorems Visually", "Green Board / Magnet Brains", "Hindi/En", "One-Shot", "Class 9 Maths Chapter 9 Circles theorems easy Hindi"),
        VideoTopicItem("v_m8", SubjectId.MATH, "Heron's Formula & Area Numericals", "Dear Sir / Green Board", "Hinglish", "40 min", "Class 9 Maths Herons Formula one shot easy Hindi"),
        VideoTopicItem("v_m9", SubjectId.MATH, "Surface Areas & Volumes (Cone/Sphere)", "PW Foundation / MKR", "Hinglish", "One-Shot", "Class 9 Maths Surface Area and Volume cone sphere Hindi"),
        VideoTopicItem("v_m10", SubjectId.MATH, "Statistics — Histogram & Freq Polygon", "Magnet Brains / Green Board", "Hinglish", "45 min", "Class 9 Maths Statistics full chapter one shot Hindi"),

        // Science
        VideoTopicItem("v_s1", SubjectId.SCIENCE, "Matter in Our Surroundings", "PW Foundation / Magnet Brains", "Hinglish", "One-Shot", "Class 9 Science Chapter 1 Matter in Our Surroundings one shot Hindi"),
        VideoTopicItem("v_s2", SubjectId.SCIENCE, "Atoms & Molecules — Formula Maker", "Physics Wallah / Science and Fun", "Hinglish", "One-Shot", "Class 9 Science Atoms and Molecules one shot Hindi"),
        VideoTopicItem("v_s3", SubjectId.SCIENCE, "Structure of the Atom (Bohr & Isotopes)", "PW Foundation / Vedantu", "Hinglish", "One-Shot", "Class 9 Science Structure of the Atom one shot Hindi"),
        VideoTopicItem("v_s4", SubjectId.SCIENCE, "Fundamental Unit of Life (Cell)", "Magnet Brains / PW", "Hinglish", "One-Shot", "Class 9 Science Fundamental Unit of Life cell one shot Hindi"),
        VideoTopicItem("v_s5", SubjectId.SCIENCE, "Tissues — Plant & Animal One-Shot", "Science and Fun / PW", "Hinglish", "One-Shot", "Class 9 Science Tissues full chapter one shot Hindi"),
        VideoTopicItem("v_s6", SubjectId.SCIENCE, "Motion — All 3 Equations Numericals", "PW Foundation / Alakh Pandey", "Hinglish", "One-Shot", "Class 9 Science Motion one shot numericals Hindi"),
        VideoTopicItem("v_s7", SubjectId.SCIENCE, "Force & Laws of Motion (Newton)", "Science and Fun / PW", "Hinglish", "One-Shot", "Class 9 Science Force and Laws of Motion one shot Hindi"),

        // English & Grammar Lab
        VideoTopicItem("v_e1", SubjectId.ENGLISH, "All 12 Tenses in 1 Easy Video", "Dear Sir", "Hinglish", "Full Class", "All 12 Tenses English Grammar trick Hindi Dear Sir"),
        VideoTopicItem("v_e2", SubjectId.ENGLISH, "Modals Full Rules + Practice", "Dear Sir / Magnet Brains", "Hinglish", "40 min", "Modals Class 9 English Grammar full explanation Hindi"),
        VideoTopicItem("v_e3", SubjectId.ENGLISH, "Active & Passive Voice Shortcut", "Dear Sir / English Connection", "Hinglish", "45 min", "Active Passive Voice Class 9 full trick Hindi"),
        VideoTopicItem("v_e4", SubjectId.ENGLISH, "Direct & Indirect Reported Speech", "Dear Sir / PW Foundation", "Hinglish", "50 min", "Direct Indirect Reported Speech Class 9 Hindi"),
        VideoTopicItem("v_e5", SubjectId.ENGLISH, "Subject-Verb Concord & Editing", "Magnet Brains / Dear Sir", "Hinglish", "40 min", "Subject Verb Concord Class 9 English Grammar Hindi"),
        VideoTopicItem("v_e6", SubjectId.ENGLISH, "Determiners, Articles & Prepositions", "Dear Sir / Vedantu", "Hinglish", "45 min", "Determiners and Prepositions Class 9 Grammar Hindi"),

        // Social Science
        VideoTopicItem("v_sst1", SubjectId.SST, "The French Revolution Full Story", "Digraj Singh Rajput / PW", "Hinglish", "One-Shot", "Class 9 History French Revolution one shot Hindi Digraj"),
        VideoTopicItem("v_sst2", SubjectId.SST, "India: Size & Location + Map Tricks", "Digraj Singh Rajput / Magnet Brains", "Hinglish", "40 min", "Class 9 Geography India Size and Location one shot Hindi"),
        VideoTopicItem("v_sst3", SubjectId.SST, "Physical Features of India", "Digraj Singh Rajput / PW", "Hinglish", "One-Shot", "Class 9 Geography Physical Features of India one shot Hindi"),
        VideoTopicItem("v_sst4", SubjectId.SST, "What is Democracy? Why Democracy?", "Digraj Singh Rajput / Magnet Brains", "Hinglish", "One-Shot", "Class 9 Civics What is Democracy Why Democracy Hindi"),

        // Hindi
        VideoTopicItem("v_h1", SubjectId.HINDI, "Do Bailon Ki Katha (Premchand)", "Magnet Brains / Hindi Adhyapak", "Hindi", "35 min", "Class 9 Hindi Do Bailon Ki Katha full explanation"),
        VideoTopicItem("v_h2", SubjectId.HINDI, "Sakhiyan & Sabad — Kabir Das", "Hindi Adhyapak / Magnet Brains", "Hindi", "30 min", "Class 9 Hindi Kabir Sakhiyan Sabad full explanation"),
        VideoTopicItem("v_h3", SubjectId.HINDI, "Upsarg, Pratyay & Samas Trick", "Hindi Adhyapak / Dear Sir", "Hindi", "40 min", "Class 9 Hindi Vyakaran Upsarg Pratyay Samas trick")
    )

    fun videosFor(subject: SubjectId?): List<VideoTopicItem> =
        if (subject == null) allVideos else allVideos.filter { it.subjectId == subject }
}
