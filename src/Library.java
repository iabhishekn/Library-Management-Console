import java.io.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;


public class Library {
    private List<Book> books;
    private List<User> users;
    private List<Transaction> txns;

    private final File dataDir = new File("data");
    private final File booksFile = new File(dataDir, "books.dat");
    private final File usersFile = new File(dataDir, "users.dat");
    private final File txnsFile  = new File(dataDir, "txns.dat");

    // config
    private final int DUE_DAYS = 14;
    private final double FINE_PER_DAY = 5.0; // ₹5 per day
    private final int MAX_BORROWS_PER_USER = 5; // borrow limit (You can change this)

    public Library() {
        loadAll();
        boolean seeded = false;
        if (books == null || books.isEmpty()) {
            seedSampleDataHardcoded();
            seeded = true;
        }
        if (users == null) users = new ArrayList<>();
        if (txns == null) txns = new ArrayList<>();
        if (seeded) saveAll();
    }

    private void seedSampleDataHardcoded() {
        books = new ArrayList<>();
        users = new ArrayList<>();
        txns  = new ArrayList<>();

        // --- Hardcoded book entries (200 books) ---
        books.add(new Book("ISBN-3001", "Effective Java", "Various", "Programming/Java", 2));
        books.add(new Book("ISBN-3002", "Core Java Volume I", "Various", "Programming/Java", 2));
        books.add(new Book("ISBN-3003", "Java: The Complete Reference", "Various", "Programming/Java", 2));
        books.add(new Book("ISBN-3004", "Thinking in Java", "Various", "Programming/Java", 2));
        books.add(new Book("ISBN-3005", "Head First Java", "Various", "Programming/Java", 2));
        books.add(new Book("ISBN-3006", "Learning Python", "Various", "Programming/Python", 2));
        books.add(new Book("ISBN-3007", "Fluent Python", "Various", "Programming/Python", 2));
        books.add(new Book("ISBN-3008", "Automate the Boring Stuff", "Various", "Programming/Python", 2));
        books.add(new Book("ISBN-3009", "Python Crash Course", "Various", "Programming/Python", 2));
        books.add(new Book("ISBN-3010", "Effective Python", "Various", "Programming/Python", 2));
        books.add(new Book("ISBN-3011", "The C++ Programming Language", "Various", "Programming/C++", 2));
        books.add(new Book("ISBN-3012", "Effective Modern C++", "Various", "Programming/C++", 2));
        books.add(new Book("ISBN-3013", "C++ Primer", "Various", "Programming/C++", 2));
        books.add(new Book("ISBN-3014", "Eloquent JavaScript", "Various", "Programming/Web", 2));
        books.add(new Book("ISBN-3015", "You Don't Know JS", "Various", "Programming/Web", 2));
        books.add(new Book("ISBN-3016", "Learning Web Design", "Various", "Programming/Web", 2));
        books.add(new Book("ISBN-3017", "Introduction to Algorithms", "Various", "DSA/Algorithms", 2));
        books.add(new Book("ISBN-3018", "Algorithm Design Manual", "Various", "DSA/Algorithms", 2));
        books.add(new Book("ISBN-3019", "Grokking Algorithms", "Various", "DSA/Algorithms", 2));
        books.add(new Book("ISBN-3020", "Data Structures and Algorithms Made Easy", "Various", "DSA/DataStructures", 2));
        books.add(new Book("ISBN-3021", "Competitive Programming 3", "Various", "DSA/DataStructures", 2));
        books.add(new Book("ISBN-3022", "Database System Concepts", "Various", "Databases/SQL", 2));
        books.add(new Book("ISBN-3023", "SQL in 10 Minutes", "Various", "Databases/SQL", 2));
        books.add(new Book("ISBN-3024", "MongoDB: The Definitive Guide", "Various", "Databases/NoSQL", 2));
        books.add(new Book("ISBN-3025", "Designing Data-Intensive Applications", "Various", "Databases/NoSQL", 2));
        books.add(new Book("ISBN-3026", "Operating System Concepts", "Various", "Systems/OS", 2));
        books.add(new Book("ISBN-3027", "Modern Operating Systems", "Various", "Systems/OS", 2));
        books.add(new Book("ISBN-3028", "Computer Networking: A Top-Down Approach", "Various", "Systems/Networking", 2));
        books.add(new Book("ISBN-3029", "TCP/IP Illustrated", "Various", "Systems/Networking", 2));
        books.add(new Book("ISBN-3030", "Hands-On Machine Learning", "Various", "AI/ML", 2));
        books.add(new Book("ISBN-3031", "Pattern Recognition and Machine Learning", "Various", "AI/ML", 2));
        books.add(new Book("ISBN-3032", "Deep Learning", "Various", "AI/DeepLearning", 2));
        books.add(new Book("ISBN-3033", "Neural Networks and Deep Learning", "Various", "AI/DeepLearning", 2));
        books.add(new Book("ISBN-3034", "Calculus", "Various", "Maths/Calculus", 2));
        books.add(new Book("ISBN-3035", "Advanced Calculus", "Various", "Maths/Calculus", 2));
        books.add(new Book("ISBN-3036", "Linear Algebra Done Right", "Various", "Maths/LinearAlgebra", 2));
        books.add(new Book("ISBN-3037", "Introduction to Linear Algebra", "Various", "Maths/LinearAlgebra", 2));
        books.add(new Book("ISBN-3038", "Discrete Mathematics and Its Applications", "Various", "Maths/Discrete", 2));
        books.add(new Book("ISBN-3039", "Concrete Mathematics", "Various", "Maths/Discrete", 2));
        books.add(new Book("ISBN-3040", "Dune", "Various", "Fiction/Sci-Fi", 2));
        books.add(new Book("ISBN-3041", "Neuromancer", "Various", "Fiction/Sci-Fi", 2));
        books.add(new Book("ISBN-3042", "The Martian", "Various", "Fiction/Sci-Fi", 2));
        books.add(new Book("ISBN-3043", "Foundation", "Various", "Fiction/Sci-Fi", 2));
        books.add(new Book("ISBN-3044", "The Hobbit", "Various", "Fiction/Fantasy", 2));
        books.add(new Book("ISBN-3045", "Name of the Wind", "Various", "Fiction/Fantasy", 2));
        books.add(new Book("ISBN-3046", "Harry Potter and the Sorcerer's Stone", "Various", "Fiction/Fantasy", 2));
        books.add(new Book("ISBN-3047", "One Piece Vol.1", "Various", "Manga/Shonen", 2));
        books.add(new Book("ISBN-3048", "Naruto Vol.1", "Various", "Manga/Shonen", 2));
        books.add(new Book("ISBN-3049", "Dragon Ball Vol.1", "Various", "Manga/Shonen", 2));
        books.add(new Book("ISBN-3050", "Berserk Vol.1", "Various", "Manga/Seinen", 2));
        books.add(new Book("ISBN-3051", "Vagabond Vol.1", "Various", "Manga/Seinen", 2));
        books.add(new Book("ISBN-3052", "Don't Make Me Think", "Various", "Design/UI/UX", 2));
        books.add(new Book("ISBN-3053", "Designing Interfaces", "Various", "Design/UI/UX", 2));
        books.add(new Book("ISBN-3054", "About Face", "Various", "Design/UI/UX", 2));
        books.add(new Book("ISBN-3055", "Kubernetes Up & Running", "Various", "Cloud/DevOps", 2));
        books.add(new Book("ISBN-3056", "The Phoenix Project", "Various", "Cloud/DevOps", 2));
        books.add(new Book("ISBN-3057", "Site Reliability Engineering", "Various", "Cloud/DevOps", 2));
        books.add(new Book("ISBN-3058", "The Web Application Hacker's Handbook", "Various", "Security/WebSec", 2));
        books.add(new Book("ISBN-3059", "Web Security for Developers", "Various", "Security/WebSec", 2));
        books.add(new Book("ISBN-3060", "Embedded C Programming", "Various", "Electronics/Embedded", 2));
        books.add(new Book("ISBN-3061", "Getting Started with Raspberry Pi", "Various", "Electronics/Embedded", 2));
        books.add(new Book("ISBN-3062", "The Lean Startup", "Various", "Business/Startup", 2));
        books.add(new Book("ISBN-3063", "Zero to One", "Various", "Business/Startup", 2));
        books.add(new Book("ISBN-3064", "Fundamentals of Physics", "Various", "Science/Physics", 2));
        books.add(new Book("ISBN-3065", "Introduction to Electrodynamics", "Various", "Science/Physics", 2));
        books.add(new Book("ISBN-3066", "Human-Computer Interaction", "Various", "HCI/Interaction", 2));
        books.add(new Book("ISBN-3067", "The Design of Everyday Things", "Various", "HCI/Interaction", 2));
        books.add(new Book("ISBN-3068", "Advanced Effective Java Concepts Vol. 4", "Various", "Programming/Java", 1));
        books.add(new Book("ISBN-3069", "Advanced Learning Python Concepts Vol. 5", "Various", "Programming/Python", 2));
        books.add(new Book("ISBN-3070", "Advanced The C++ Programming Language Concepts Vol. 1", "Various", "Programming/C++", 3));
        books.add(new Book("ISBN-3071", "Advanced Eloquent JavaScript Concepts Vol. 2", "Various", "Programming/Web", 4));
        books.add(new Book("ISBN-3072", "Advanced Introduction to Algorithms Concepts Vol. 3", "Various", "DSA/Algorithms", 1));
        books.add(new Book("ISBN-3073", "Advanced Data Structures and Algorithms Made Easy Concepts Vol. 4", "Various", "DSA/DataStructures", 2));
        books.add(new Book("ISBN-3074", "Advanced Database System Concepts Concepts Vol. 5", "Various", "Databases/SQL", 3));
        books.add(new Book("ISBN-3075", "Advanced MongoDB: The Definitive Guide Concepts Vol. 1", "Various", "Databases/NoSQL", 4));
        books.add(new Book("ISBN-3076", "Advanced Operating System Concepts Concepts Vol. 2", "Various", "Systems/OS", 1));
        books.add(new Book("ISBN-3077", "Advanced Computer Networking: A Top-Down Approach Concepts Vol. 3", "Various", "Systems/Networking", 2));
        books.add(new Book("ISBN-3078", "Advanced Hands-On Machine Learning Concepts Vol. 4", "Various", "AI/ML", 3));
        books.add(new Book("ISBN-3079", "Advanced Deep Learning Concepts Vol. 5", "Various", "AI/DeepLearning", 4));
        books.add(new Book("ISBN-3080", "Advanced Calculus Concepts Vol. 1", "Various", "Maths/Calculus", 1));
        books.add(new Book("ISBN-3081", "Advanced Linear Algebra Done Right Concepts Vol. 2", "Various", "Maths/LinearAlgebra", 2));
        books.add(new Book("ISBN-3082", "Advanced Discrete Mathematics and Its Applications Concepts Vol. 3", "Various", "Maths/Discrete", 3));
        books.add(new Book("ISBN-3083", "Advanced Dune Concepts Vol. 4", "Various", "Fiction/Sci-Fi", 4));
        books.add(new Book("ISBN-3084", "Advanced The Hobbit Concepts Vol. 5", "Various", "Fiction/Fantasy", 1));
        books.add(new Book("ISBN-3085", "Advanced One Piece Vol.1 Concepts Vol. 1", "Various", "Manga/Shonen", 2));
        books.add(new Book("ISBN-3086", "Advanced Berserk Vol.1 Concepts Vol. 2", "Various", "Manga/Seinen", 3));
        books.add(new Book("ISBN-3087", "Advanced Don't Make Me Think Concepts Vol. 3", "Various", "Design/UI/UX", 4));
        books.add(new Book("ISBN-3088", "Advanced Kubernetes Up & Running Concepts Vol. 4", "Various", "Cloud/DevOps", 1));
        books.add(new Book("ISBN-3089", "Advanced The Web Application Hacker's Handbook Concepts Vol. 5", "Various", "Security/WebSec", 2));
        books.add(new Book("ISBN-3090", "Advanced Embedded C Programming Concepts Vol. 1", "Various", "Electronics/Embedded", 3));
        books.add(new Book("ISBN-3091", "Advanced The Lean Startup Concepts Vol. 2", "Various", "Business/Startup", 4));
        books.add(new Book("ISBN-3092", "Advanced Fundamentals of Physics Concepts Vol. 3", "Various", "Science/Physics", 1));
        books.add(new Book("ISBN-3093", "Advanced Human-Computer Interaction Concepts Vol. 4", "Various", "HCI/Interaction", 2));
        books.add(new Book("ISBN-3094", "Advanced Effective Java Concepts Vol. 5", "Various", "Programming/Java", 3));
        books.add(new Book("ISBN-3095", "Advanced Learning Python Concepts Vol. 1", "Various", "Programming/Python", 4));
        books.add(new Book("ISBN-3096", "Advanced The C++ Programming Language Concepts Vol. 2", "Various", "Programming/C++", 1));
        books.add(new Book("ISBN-3097", "Advanced Eloquent JavaScript Concepts Vol. 3", "Various", "Programming/Web", 2));
        books.add(new Book("ISBN-3098", "Advanced Introduction to Algorithms Concepts Vol. 4", "Various", "DSA/Algorithms", 3));
        books.add(new Book("ISBN-3099", "Advanced Data Structures and Algorithms Made Easy Concepts Vol. 5", "Various", "DSA/DataStructures", 4));
        books.add(new Book("ISBN-3100", "Advanced Database System Concepts Concepts Vol. 1", "Various", "Databases/SQL", 1));
        books.add(new Book("ISBN-3101", "Advanced MongoDB: The Definitive Guide Concepts Vol. 2", "Various", "Databases/NoSQL", 2));
        books.add(new Book("ISBN-3102", "Advanced Operating System Concepts Concepts Vol. 3", "Various", "Systems/OS", 3));
        books.add(new Book("ISBN-3103", "Advanced Computer Networking: A Top-Down Approach Concepts Vol. 4", "Various", "Systems/Networking", 4));
        books.add(new Book("ISBN-3104", "Advanced Hands-On Machine Learning Concepts Vol. 5", "Various", "AI/ML", 1));
        books.add(new Book("ISBN-3105", "Advanced Deep Learning Concepts Vol. 1", "Various", "AI/DeepLearning", 2));
        books.add(new Book("ISBN-3106", "Advanced Calculus Concepts Vol. 2", "Various", "Maths/Calculus", 3));
        books.add(new Book("ISBN-3107", "Advanced Linear Algebra Done Right Concepts Vol. 3", "Various", "Maths/LinearAlgebra", 4));
        books.add(new Book("ISBN-3108", "Advanced Discrete Mathematics and Its Applications Concepts Vol. 4", "Various", "Maths/Discrete", 1));
        books.add(new Book("ISBN-3109", "Advanced Dune Concepts Vol. 5", "Various", "Fiction/Sci-Fi", 2));
        books.add(new Book("ISBN-3110", "Advanced The Hobbit Concepts Vol. 1", "Various", "Fiction/Fantasy", 3));
        books.add(new Book("ISBN-3111", "Advanced One Piece Vol.1 Concepts Vol. 2", "Various", "Manga/Shonen", 4));
        books.add(new Book("ISBN-3112", "Advanced Berserk Vol.1 Concepts Vol. 3", "Various", "Manga/Seinen", 1));
        books.add(new Book("ISBN-3113", "Advanced Don't Make Me Think Concepts Vol. 4", "Various", "Design/UI/UX", 2));
        books.add(new Book("ISBN-3114", "Advanced Kubernetes Up & Running Concepts Vol. 5", "Various", "Cloud/DevOps", 3));
        books.add(new Book("ISBN-3115", "Advanced The Web Application Hacker's Handbook Concepts Vol. 1", "Various", "Security/WebSec", 4));
        books.add(new Book("ISBN-3116", "Advanced Embedded C Programming Concepts Vol. 2", "Various", "Electronics/Embedded", 1));
        books.add(new Book("ISBN-3117", "Advanced The Lean Startup Concepts Vol. 3", "Various", "Business/Startup", 2));
        books.add(new Book("ISBN-3118", "Advanced Fundamentals of Physics Concepts Vol. 4", "Various", "Science/Physics", 3));
        books.add(new Book("ISBN-3119", "Advanced Human-Computer Interaction Concepts Vol. 5", "Various", "HCI/Interaction", 4));
        books.add(new Book("ISBN-3120", "Advanced Effective Java Concepts Vol. 1", "Various", "Programming/Java", 1));
        books.add(new Book("ISBN-3121", "Advanced Learning Python Concepts Vol. 2", "Various", "Programming/Python", 2));
        books.add(new Book("ISBN-3122", "Advanced The C++ Programming Language Concepts Vol. 3", "Various", "Programming/C++", 3));
        books.add(new Book("ISBN-3123", "Advanced Eloquent JavaScript Concepts Vol. 4", "Various", "Programming/Web", 4));
        books.add(new Book("ISBN-3124", "Advanced Introduction to Algorithms Concepts Vol. 5", "Various", "DSA/Algorithms", 1));
        books.add(new Book("ISBN-3125", "Advanced Data Structures and Algorithms Made Easy Concepts Vol. 1", "Various", "DSA/DataStructures", 2));
        books.add(new Book("ISBN-3126", "Advanced Database System Concepts Concepts Vol. 2", "Various", "Databases/SQL", 3));
        books.add(new Book("ISBN-3127", "Advanced MongoDB: The Definitive Guide Concepts Vol. 3", "Various", "Databases/NoSQL", 4));
        books.add(new Book("ISBN-3128", "Advanced Operating System Concepts Concepts Vol. 4", "Various", "Systems/OS", 1));
        books.add(new Book("ISBN-3129", "Advanced Computer Networking: A Top-Down Approach Concepts Vol. 5", "Various", "Systems/Networking", 2));
        books.add(new Book("ISBN-3130", "Advanced Hands-On Machine Learning Concepts Vol. 1", "Various", "AI/ML", 3));
        books.add(new Book("ISBN-3131", "Advanced Deep Learning Concepts Vol. 2", "Various", "AI/DeepLearning", 4));
        books.add(new Book("ISBN-3132", "Advanced Calculus Concepts Vol. 3", "Various", "Maths/Calculus", 1));
        books.add(new Book("ISBN-3133", "Advanced Linear Algebra Done Right Concepts Vol. 4", "Various", "Maths/LinearAlgebra", 2));
        books.add(new Book("ISBN-3134", "Advanced Discrete Mathematics and Its Applications Concepts Vol. 5", "Various", "Maths/Discrete", 3));
        books.add(new Book("ISBN-3135", "Advanced Dune Concepts Vol. 1", "Various", "Fiction/Sci-Fi", 4));
        books.add(new Book("ISBN-3136", "Advanced The Hobbit Concepts Vol. 2", "Various", "Fiction/Fantasy", 1));
        books.add(new Book("ISBN-3137", "Advanced One Piece Vol.1 Concepts Vol. 3", "Various", "Manga/Shonen", 2));
        books.add(new Book("ISBN-3138", "Advanced Berserk Vol.1 Concepts Vol. 4", "Various", "Manga/Seinen", 3));
        books.add(new Book("ISBN-3139", "Advanced Don't Make Me Think Concepts Vol. 5", "Various", "Design/UI/UX", 4));
        books.add(new Book("ISBN-3140", "Advanced Kubernetes Up & Running Concepts Vol. 1", "Various", "Cloud/DevOps", 1));
        books.add(new Book("ISBN-3141", "Advanced The Web Application Hacker's Handbook Concepts Vol. 2", "Various", "Security/WebSec", 2));
        books.add(new Book("ISBN-3142", "Advanced Embedded C Programming Concepts Vol. 3", "Various", "Electronics/Embedded", 3));
        books.add(new Book("ISBN-3143", "Advanced The Lean Startup Concepts Vol. 4", "Various", "Business/Startup", 4));
        books.add(new Book("ISBN-3144", "Advanced Fundamentals of Physics Concepts Vol. 5", "Various", "Science/Physics", 1));
        books.add(new Book("ISBN-3145", "Advanced Human-Computer Interaction Concepts Vol. 1", "Various", "HCI/Interaction", 2));
        books.add(new Book("ISBN-3146", "Advanced Effective Java Concepts Vol. 2", "Various", "Programming/Java", 3));
        books.add(new Book("ISBN-3147", "Advanced Learning Python Concepts Vol. 3", "Various", "Programming/Python", 4));
        books.add(new Book("ISBN-3148", "Advanced The C++ Programming Language Concepts Vol. 4", "Various", "Programming/C++", 1));
        books.add(new Book("ISBN-3149", "Advanced Eloquent JavaScript Concepts Vol. 5", "Various", "Programming/Web", 2));
        books.add(new Book("ISBN-3150", "Advanced Introduction to Algorithms Concepts Vol. 1", "Various", "DSA/Algorithms", 3));
        books.add(new Book("ISBN-3151", "Advanced Data Structures and Algorithms Made Easy Concepts Vol. 2", "Various", "DSA/DataStructures", 4));
        books.add(new Book("ISBN-3152", "Advanced Database System Concepts Concepts Vol. 3", "Various", "Databases/SQL", 1));
        books.add(new Book("ISBN-3153", "Advanced MongoDB: The Definitive Guide Concepts Vol. 4", "Various", "Databases/NoSQL", 2));
        books.add(new Book("ISBN-3154", "Advanced Operating System Concepts Concepts Vol. 5", "Various", "Systems/OS", 3));
        books.add(new Book("ISBN-3155", "Advanced Computer Networking: A Top-Down Approach Concepts Vol. 1", "Various", "Systems/Networking", 4));
        books.add(new Book("ISBN-3156", "Advanced Hands-On Machine Learning Concepts Vol. 2", "Various", "AI/ML", 1));
        books.add(new Book("ISBN-3157", "Advanced Deep Learning Concepts Vol. 3", "Various", "AI/DeepLearning", 2));
        books.add(new Book("ISBN-3158", "Advanced Calculus Concepts Vol. 4", "Various", "Maths/Calculus", 3));
        books.add(new Book("ISBN-3159", "Advanced Linear Algebra Done Right Concepts Vol. 5", "Various", "Maths/LinearAlgebra", 4));
        books.add(new Book("ISBN-3160", "Advanced Discrete Mathematics and Its Applications Concepts Vol. 1", "Various", "Maths/Discrete", 1));
        books.add(new Book("ISBN-3161", "Advanced Dune Concepts Vol. 2", "Various", "Fiction/Sci-Fi", 2));
        books.add(new Book("ISBN-3162", "Advanced The Hobbit Concepts Vol. 3", "Various", "Fiction/Fantasy", 3));
        books.add(new Book("ISBN-3163", "Advanced One Piece Vol.1 Concepts Vol. 4", "Various", "Manga/Shonen", 4));
        books.add(new Book("ISBN-3164", "Advanced Berserk Vol.1 Concepts Vol. 5", "Various", "Manga/Seinen", 1));
        books.add(new Book("ISBN-3165", "Advanced Don't Make Me Think Concepts Vol. 1", "Various", "Design/UI/UX", 2));
        books.add(new Book("ISBN-3166", "Advanced Kubernetes Up & Running Concepts Vol. 2", "Various", "Cloud/DevOps", 3));
        books.add(new Book("ISBN-3167", "Advanced The Web Application Hacker's Handbook Concepts Vol. 3", "Various", "Security/WebSec", 4));
        books.add(new Book("ISBN-3168", "Advanced Embedded C Programming Concepts Vol. 4", "Various", "Electronics/Embedded", 1));
        books.add(new Book("ISBN-3169", "Advanced The Lean Startup Concepts Vol. 5", "Various", "Business/Startup", 2));
        books.add(new Book("ISBN-3170", "Advanced Fundamentals of Physics Concepts Vol. 1", "Various", "Science/Physics", 3));
        books.add(new Book("ISBN-3171", "Advanced Human-Computer Interaction Concepts Vol. 2", "Various", "HCI/Interaction", 4));
        books.add(new Book("ISBN-3172", "Advanced Effective Java Concepts Vol. 3", "Various", "Programming/Java", 1));
        books.add(new Book("ISBN-3173", "Advanced Learning Python Concepts Vol. 4", "Various", "Programming/Python", 2));
        books.add(new Book("ISBN-3174", "Advanced The C++ Programming Language Concepts Vol. 5", "Various", "Programming/C++", 3));
        books.add(new Book("ISBN-3175", "Advanced Eloquent JavaScript Concepts Vol. 1", "Various", "Programming/Web", 4));
        books.add(new Book("ISBN-3176", "Advanced Introduction to Algorithms Concepts Vol. 2", "Various", "DSA/Algorithms", 1));
        books.add(new Book("ISBN-3177", "Advanced Data Structures and Algorithms Made Easy Concepts Vol. 3", "Various", "DSA/DataStructures", 2));
        books.add(new Book("ISBN-3178", "Advanced Database System Concepts Concepts Vol. 4", "Various", "Databases/SQL", 3));
        books.add(new Book("ISBN-3179", "Advanced MongoDB: The Definitive Guide Concepts Vol. 5", "Various", "Databases/NoSQL", 4));
        books.add(new Book("ISBN-3180", "Advanced Operating System Concepts Concepts Vol. 1", "Various", "Systems/OS", 1));
        books.add(new Book("ISBN-3181", "Advanced Computer Networking: A Top-Down Approach Concepts Vol. 2", "Various", "Systems/Networking", 2));
        books.add(new Book("ISBN-3182", "Advanced Hands-On Machine Learning Concepts Vol. 3", "Various", "AI/ML", 3));
        books.add(new Book("ISBN-3183", "Advanced Deep Learning Concepts Vol. 4", "Various", "AI/DeepLearning", 4));
        books.add(new Book("ISBN-3184", "Advanced Calculus Concepts Vol. 5", "Various", "Maths/Calculus", 1));
        books.add(new Book("ISBN-3185", "Advanced Linear Algebra Done Right Concepts Vol. 1", "Various", "Maths/LinearAlgebra", 2));
        books.add(new Book("ISBN-3186", "Advanced Discrete Mathematics and Its Applications Concepts Vol. 2", "Various", "Maths/Discrete", 3));
        books.add(new Book("ISBN-3187", "Advanced Dune Concepts Vol. 3", "Various", "Fiction/Sci-Fi", 4));
        books.add(new Book("ISBN-3188", "Advanced The Hobbit Concepts Vol. 4", "Various", "Fiction/Fantasy", 1));
        books.add(new Book("ISBN-3189", "Advanced One Piece Vol.1 Concepts Vol. 5", "Various", "Manga/Shonen", 2));
        books.add(new Book("ISBN-3190", "Advanced Berserk Vol.1 Concepts Vol. 1", "Various", "Manga/Seinen", 3));
        books.add(new Book("ISBN-3191", "Advanced Don't Make Me Think Concepts Vol. 2", "Various", "Design/UI/UX", 4));
        books.add(new Book("ISBN-3192", "Advanced Kubernetes Up & Running Concepts Vol. 3", "Various", "Cloud/DevOps", 1));
        books.add(new Book("ISBN-3193", "Advanced The Web Application Hacker's Handbook Concepts Vol. 4", "Various", "Security/WebSec", 2));
        books.add(new Book("ISBN-3194", "Advanced Embedded C Programming Concepts Vol. 5", "Various", "Electronics/Embedded", 3));
        books.add(new Book("ISBN-3195", "Advanced The Lean Startup Concepts Vol. 1", "Various", "Business/Startup", 4));
        books.add(new Book("ISBN-3196", "Advanced Fundamentals of Physics Concepts Vol. 2", "Various", "Science/Physics", 1));
        books.add(new Book("ISBN-3197", "Advanced Human-Computer Interaction Concepts Vol. 3", "Various", "HCI/Interaction", 2));
        books.add(new Book("ISBN-3198", "Advanced Effective Java Concepts Vol. 4", "Various", "Programming/Java", 3));
        books.add(new Book("ISBN-3199", "Advanced Learning Python Concepts Vol. 5", "Various", "Programming/Python", 4));
        books.add(new Book("ISBN-3200", "Advanced The C++ Programming Language Concepts Vol. 1", "Various", "Programming/C++", 1));

        // --- Users ---
        users.add(new User("24BCE11234", "Rohan Sharma", "student", "4821"));
        users.add(new User("23BAI11045", "Priya Verma", "student", "9012"));
        users.add(new User("22BSA11456", "Aryan Gupta", "student", "5521"));
        users.add(new User("25BCY11329", "Neha Singh", "student", "7362"));
        users.add(new User("24BHI11834", "Vikas Yadav", "student", "2251"));
        users.add(new User("23BOE11678", "Ishita Kapoor", "student", "1190"));
        users.add(new User("22BAS11723", "Kunal Patel", "student", "8851"));
        users.add(new User("24BEY11987", "Sanjay Rao", "student", "7742"));
        users.add(new User("25BCA11562", "Megha Jain", "student", "6613"));
        users.add(new User("23MCA11892", "Aditi Mishra", "student", "9930"));

        users.add(new User("24MIP11023", "Harshit Choudhary", "student", "5002"));
        users.add(new User("22MIM11267", "Ritika Soni", "student", "9088"));
        users.add(new User("23BAC11478", "Rohit Kumar", "student", "7214"));
        users.add(new User("25BMR11845", "Kiran Bose", "student", "4420"));
        users.add(new User("24MEI11904", "Shivani Nair", "student", "3321"));
        users.add(new User("23BCE11109", "Aditya Pandey", "student", "2099"));
        users.add(new User("22BAI11788", "Sahil Malhotra", "student", "1094"));
        users.add(new User("25BSA11033", "Tanvi Krishnan", "student", "4830"));
        users.add(new User("24BCY11930", "Kabir Mehta", "student", "9981"));
        users.add(new User("22BHI11520", "Aman Kulkarni", "student", "5572"));

        users.add(new User("23BOE11210", "Simran Kaur", "student", "4462"));
        users.add(new User("25BAS11055", "Nikhil Sharma", "student", "3301"));
        users.add(new User("24BEY11812", "Karthik Reddy", "student", "8817"));
        users.add(new User("22BCA11789", "Varun Sethi", "student", "4480"));
        users.add(new User("25MCA11400", "Sneha Iyer", "student", "9902"));
        users.add(new User("24MIP11345", "Rachit Arora", "student", "6013"));
        users.add(new User("22MIM11923", "Divya Singh", "student", "7341"));
        users.add(new User("23BAC11864", "Aniket Chavan", "student", "2209"));
        users.add(new User("25BMR11678", "Harsh Raj", "student", "7772"));
        users.add(new User("24MEI11890", "Tanya Rawal", "student", "8821"));

        users.add(new User("22BCE11067", "Deepak Mishra", "student", "1700"));
        users.add(new User("23BAI11987", "Shreya Banerjee", "student", "3021"));
        users.add(new User("24BSA11654", "Rudra Singh", "student", "5583"));
        users.add(new User("25BCY11977", "Mitali Bansal", "student", "1192"));
        users.add(new User("22BHI11831", "Ayush Tiwari", "student", "9901"));
        users.add(new User("24BOE11089", "Riya Jaiswal", "student", "8992"));
        users.add(new User("25BAS11234", "Devansh Khare", "student", "7712"));
        users.add(new User("23BEY11921", "Snehal Patil", "student", "6619"));
        users.add(new User("22BCA11023", "Aarav Joshi", "student", "5520"));
        users.add(new User("25MCA11911", "Manav Shetty", "student", "1123"));

        users.add(new User("24MIP11954", "Ishaan Grover", "student", "8271"));
        users.add(new User("23MIM11834", "Sejal Kulkarni", "student", "4401"));
        users.add(new User("22BAC11532", "Dhruv Rana", "student", "1184"));
        users.add(new User("25BMR11441", "Kritika Singh", "student", "7764"));
        users.add(new User("24MEI11076", "Shyam Sundar", "student", "2231"));
        users.add(new User("23BCE11954", "Nitin Pal", "student", "9920"));
        users.add(new User("22BAI11114", "Riya Mahajan", "student", "3371"));
        users.add(new User("25BSA11905", "Tarun Mehra", "student", "5412"));
        users.add(new User("24BCY11344", "Asha Nambiar", "student", "7725"));
        users.add(new User("23BHI11578", "Kavin Thomas", "student", "6623"));

        users.add(new User("25BOE11988", "Pooja Lamba", "student", "5592"));
        users.add(new User("24BAS11102", "Sarthak Goyal", "student", "9001"));
        users.add(new User("22BEY11399", "Aditya Rao", "student", "3111"));
        users.add(new User("25BCA11955", "Komal Jain", "student", "4223"));
        users.add(new User("24MCA11823", "Yogesh Pawar", "student", "1782"));
        users.add(new User("23MIP11566", "Rishab Saxena", "student", "6763"));
        users.add(new User("25MIM11782", "Jhanvi Menon", "student", "8800"));
        users.add(new User("22BAC11287", "Harshit Vyas", "student", "9152"));
        users.add(new User("23BMR11901", "Yashwant Kumar", "student", "4472"));
        users.add(new User("25MEI11723", "Pallavi Sharma", "student", "5563"));

        // --- Transactions ---
        // sample transactions (small set)
        LocalDate now = LocalDate.now();
        Transaction t1 = new Transaction("TXN1", "24BCE10101", "ISBN-3001", now.minusDays(20));
        txns.add(t1);
        Book b1 = findBookInList("ISBN-3001"); if (b1!=null) b1.borrowOne();
        Transaction t2 = new Transaction("TXN2", "24BCE10102", "ISBN-3002", now.minusDays(10));
        t2.close(now, 0.0); txns.add(t2); Book b2 = findBookInList("ISBN-3002"); if (b2!=null){ b2.borrowOne(); b2.returnOne(); }
        
        // ===== 10 Users With Pre-existing Fines =====

        // 1 — Rohan Sharma | 11 days late
        Transaction fx1 = new Transaction("FTXN1", "24BCE11234", "ISBN-3001", now.minusDays(25));
        txns.add(fx1);
        Book fb1 = findBookInList("ISBN-3001"); if (fb1!=null) fb1.borrowOne();

        // 2 — Priya Verma | 20 days late
        Transaction fx2 = new Transaction("FTXN2", "23BAI11045", "ISBN-3004", now.minusDays(34));
        txns.add(fx2);
        Book fb2 = findBookInList("ISBN-3004"); if (fb2!=null) fb2.borrowOne();

        // 3 — Aryan Gupta | 5 days late
        Transaction fx3 = new Transaction("FTXN3", "22BSA11456", "ISBN-3006", now.minusDays(19));
        txns.add(fx3);
        Book fb3 = findBookInList("ISBN-3006"); if (fb3!=null) fb3.borrowOne();

        // 4 — Neha Singh | 18 days late
        Transaction fx4 = new Transaction("FTXN4", "25BCY11329", "ISBN-3008", now.minusDays(32));
        txns.add(fx4);
        Book fb4 = findBookInList("ISBN-3008"); if (fb4!=null) fb4.borrowOne();

        // 5 — Vikas Yadav | 10 days late
        Transaction fx5 = new Transaction("FTXN5", "24BHI11834", "ISBN-3012", now.minusDays(24));
        txns.add(fx5);
        Book fb5 = findBookInList("ISBN-3012"); if (fb5!=null) fb5.borrowOne();

        // 6 — Ishita Kapoor | 30 days late
        Transaction fx6 = new Transaction("FTXN6", "23BOE11678", "ISBN-3015", now.minusDays(44));
        txns.add(fx6);
        Book fb6 = findBookInList("ISBN-3015"); if (fb6!=null) fb6.borrowOne();

        // 7 — Kunal Patel | 14 days late
        Transaction fx7 = new Transaction("FTXN7", "22BAS11723", "ISBN-3019", now.minusDays(28));
        txns.add(fx7);
        Book fb7 = findBookInList("ISBN-3019"); if (fb7!=null) fb7.borrowOne();

        // 8 — Sanjay Rao | 7 days late
        Transaction fx8 = new Transaction("FTXN8", "24BEY11987", "ISBN-3021", now.minusDays(21));
        txns.add(fx8);
        Book fb8 = findBookInList("ISBN-3021"); if (fb8!=null) fb8.borrowOne();

        // 9 — Megha Jain | 22 days late
        Transaction fx9 = new Transaction("FTXN9", "25BCA11562", "ISBN-3025", now.minusDays(36));
        txns.add(fx9);
        Book fb9 = findBookInList("ISBN-3025"); if (fb9!=null) fb9.borrowOne();

        // 10 — Aditi Mishra | 40 days late
        Transaction fx10 = new Transaction("FTXN10", "23MCA11892", "ISBN-3029", now.minusDays(54));
        txns.add(fx10);
        Book fb10 = findBookInList("ISBN-3029"); if (fb10!=null) fb10.borrowOne();
    }

    // helper: find book in current books list by isbn
    private Book findBookInList(String isbn) {
        if (isbn == null || books == null) return null;
        for (Book b : books) if (b.getIsbn().equalsIgnoreCase(isbn)) return b;
        return null;
    }

    // ---------------- persistence ----------------
    @SuppressWarnings("unchecked")
    private <T> List<T> readList(File f) {
        if (!f.exists()) return new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            Object obj = ois.readObject();
            return (List<T>) obj;
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    private void writeList(File f, List<?> list) {
        try {
            dataDir.mkdirs();
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(f))) {
                oos.writeObject(list);
            }
        } catch (IOException e) {
            System.out.println("Failed to write " + f.getName());
        }
    }

    public void loadAll() {
        books = readList(booksFile);
        users = readList(usersFile);
        txns  = readList(txnsFile);
    }

    public void saveAll() {
        writeList(booksFile, books);
        writeList(usersFile, users);
        writeList(txnsFile, txns);
    }

    // ------------- Book & User ops --------------
    public List<Book> listBooks() { return books == null ? new ArrayList<>() : books; }

    public Book findBookByIsbn(String isbn) { return findBookInList(isbn); }

    public List<Book> searchBooks(String q) {
        if (q == null) return new ArrayList<>();
        String ql = q.toLowerCase();
        List<Book> out = new ArrayList<>();
        for (Book b : listBooks()) {
            if (b.getTitle().toLowerCase().contains(ql) ||
                b.getAuthor().toLowerCase().contains(ql) ||
                b.getIsbn().toLowerCase().contains(ql) ||
                b.getSection().toLowerCase().contains(ql)) {
                out.add(b);
            }
        }
        return out;
    }

    public void addBook(Book b) {
        if (b == null) return;
        Book existing = findBookByIsbn(b.getIsbn());
        if (existing != null) existing.increaseCopies(b.getTotalCopies());
        else books.add(b);
        saveAll();
    }

    public User findUserById(String id) {
        if (id == null || users == null) return null;
        for (User u : users) if (u.getId().equalsIgnoreCase(id)) return u;
        return null;
    }

    public void addUser(User u) {
        if (u == null) return;
        if (findUserById(u.getId()) != null) {
            System.out.println("User already exists.");
            return;
        }
        users.add(u);
        saveAll();
    }

    public int countOpenBorrows(String userId) {
        if (userId == null) return 0;
        int c = 0;
        for (Transaction t : txns) {
            if (t.getUserId().equalsIgnoreCase(userId) && t.getReturnDate() == null) c++;
        }
        return c;
    }

    public String borrowBook(String userId, String isbn) {
        User u = findUserById(userId);
        if (u == null) return "User not found.";
        Book b = findBookByIsbn(isbn);
        if (b == null) return "Book not found.";

        int currentlyBorrowed = countOpenBorrows(userId);
        if (currentlyBorrowed >= MAX_BORROWS_PER_USER) {
            return "Borrow limit reached (" + MAX_BORROWS_PER_USER + "). Return existing books before borrowing more.";
        }

        if (!b.borrowOne()) return "No copies available.";

        String txnId = "TXN" + (txns.size() + 1);
        Transaction t = new Transaction(txnId, userId, isbn, LocalDate.now());
        txns.add(t);
        saveAll();
        return "Borrowed. TXN ID: " + txnId + " | Due in " + DUE_DAYS + " days.";
    }

    public String returnBook(String txnId) {
        Transaction t = txns.stream().filter(x -> x.getTxnId().equalsIgnoreCase(txnId)).findFirst().orElse(null);
        if (t == null) return "Transaction not found.";
        if (t.getReturnDate() != null) return "Already returned.";

        Book b = findBookByIsbn(t.getIsbn());
        if (b != null) b.returnOne();

        LocalDate ret = LocalDate.now();
        long days = ChronoUnit.DAYS.between(t.getBorrowDate(), ret);
        double fine = 0;
        if (days > DUE_DAYS) fine = (days - DUE_DAYS) * FINE_PER_DAY;

        t.close(ret, fine);
        saveAll();
        if (fine > 0) {
            return String.format("Returned. Fine ₹%.2f for %d late days.", fine, (days - DUE_DAYS));
        } else {
            return "Returned. No fine.";
        }
    }

    public List<Transaction> listOpenTxns() {
        List<Transaction> out = new ArrayList<>();
        for (Transaction t : txns) if (t.getReturnDate() == null) out.add(t);
        return out;
    }

    public List<Transaction> listAllTxns() { return txns; }

    public List<Transaction> listUserTransactions(String userId) {
        List<Transaction> out = new ArrayList<>();
        for (Transaction t : txns) if (t.getUserId().equalsIgnoreCase(userId)) out.add(t);
        return out;
    }

    public double getOutstandingFine(String userId) {
        double total = 0.0;
        LocalDate now = LocalDate.now();
        for (Transaction t : txns) {
            if (!t.getUserId().equalsIgnoreCase(userId)) continue;
            if (t.getReturnDate() == null) {
                long days = ChronoUnit.DAYS.between(t.getBorrowDate(), now);
                if (days > DUE_DAYS) total += (days - DUE_DAYS) * FINE_PER_DAY;
            }
        }
        return total;
    }

    public List<Book> mostBorrowedBooks(int topN) {
        List<Book> copy = new ArrayList<>(listBooks());
        copy.sort((a,b) -> Integer.compare(b.getBorrowCount(), a.getBorrowCount()));
        return copy.subList(0, Math.min(topN, copy.size()));
    }

    public List<Transaction> getOverdueTransactions() {
        List<Transaction> out = new ArrayList<>();
        LocalDate now = LocalDate.now();
        for (Transaction t : txns) {
            if (t.getReturnDate() != null) continue;
            long days = ChronoUnit.DAYS.between(t.getBorrowDate(), now);
            if (days > DUE_DAYS) out.add(t);
        }
        return out;
    }

    public double totalOutstandingFines() {
        double total = 0.0;
        LocalDate now = LocalDate.now();
        for (Transaction t : getOverdueTransactions()) {
            long days = ChronoUnit.DAYS.between(t.getBorrowDate(), now);
            if (days > DUE_DAYS) total += (days - DUE_DAYS) * FINE_PER_DAY;
        }
        return total;
    }

    public List<String> getSections() {
        Set<String> s = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        for (Book b : listBooks()) {
            if (b.getSection() == null) continue;
            String sec = b.getSection();
            String top = sec.contains("/") ? sec.split("/")[0].trim() : sec.trim();
            if (!top.isEmpty()) s.add(top);
        }
        return new ArrayList<>(s);
    }

    public List<String> getSubsections(String topSection) {
        if (topSection == null) return new ArrayList<>();
        Set<String> s = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        for (Book b : listBooks()) {
            if (b.getSection() == null) continue;
            String sec = b.getSection();
            if (sec.toLowerCase().startsWith(topSection.toLowerCase() + "/")) {
                String[] parts = sec.split("/", 2);
                if (parts.length > 1) s.add(parts[1].trim());
            }
        }
        return new ArrayList<>(s);
    }

    public List<Book> booksBySection(String prefix) {
        if (prefix == null) return new ArrayList<>();
        String p = prefix.toLowerCase();
        List<Book> out = new ArrayList<>();
        for (Book b : listBooks()) {
            if (b.getSection() != null && b.getSection().toLowerCase().startsWith(p)) out.add(b);
        }
        return out;
    }

    public int getDueDays() { return DUE_DAYS; }
    public double getFinePerDay() { return FINE_PER_DAY; }
    public int getMaxBorrowsPerUser() { return MAX_BORROWS_PER_USER; }
}