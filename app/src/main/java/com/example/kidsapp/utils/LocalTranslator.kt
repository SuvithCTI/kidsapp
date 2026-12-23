package com.example.kidsapp.utils

object LocalTranslator {

    private val tamilMap = mapOf(
        // Home & General
        "Hello, Little Star!" to "வணக்கம், லிட்டில் ஸ்டார்!",
        "Ready to learn today?" to "இன்று கற்றுக்கொள்ள தயாரா?",
        "Your Learning Progress" to "உங்கள் கற்றல் முன்னேற்றம்",
        "⭐ Great Job!" to "⭐ சிறந்த வேலை!",
        "Great Job!" to "சிறந்த வேலை!",
        "Learn" to "கற்றல்",
        "(Letters & Numbers)" to "(எழுத்துக்கள் & எண்கள்)",
        "Play" to "விளையாட்டு",
        "Fun Games" to "வேடிக்கையான விளையாட்டுகள்",
        "Sing" to "பாடல்கள்",
        "Rhymes & Songs" to "ரைம்கள் & பாடல்கள்",
        "Stories" to "கதைகள்",
        "Read & Enjoy" to "படித்து மகிழுங்கள்",
        "Today's Challenge" to "இன்றைய சவால்",
        "Complete Tasks" to "பணிகளை முடிக்கவும்",
        "Home" to "முகப்பு",
        "My Learning" to "என் கற்றல்",
        "Profile" to "சுயவிவரம்",

        // Avatar & Onboarding
        "Choose Your Avatar" to "உங்கள் அவதாரை தேர்வு செய்யவும்",
        "Pick a character you like!" to "உங்களுக்கு பிடித்த கதாபாத்திரத்தை தேர்வு செய்யவும்!",
        "Enter your name" to "உங்கள் பெயரை உள்ளிடவும்",
        "Continue" to "தொடரவும்",
        "Choose Your Language" to "மொழியைத் தேர்ந்தெடுக்கவும்",
        "Select a language to continue" to "தொடர ஒரு மொழியைத் தேர்ந்தெடுக்கவும்",

        // Learn Categories
        "Let's Learn!" to "கற்றுக்கொள்வோம்!",
        "Tap on a category" to "ஒரு வகையைத் தொடுங்கள்",
        "ABC Letters" to "ஆங்கில எழுத்துக்கள்",
        "Tamil Letters" to "தமிழ் எழுத்துக்கள்",
        "123 Numbers" to "123 எண்கள்",
        "Shapes" to "வடிவங்கள்",
        "Colors" to "வண்ணங்கள்",
        "Fruits & Veggies" to "பழங்கள் & காய்கறிகள்",
        "Animals" to "விலங்குகள்",
        "Body Parts" to "உடல் உறுப்புகள்",

        // Numbers
        "Learn Numbers" to "எண்களைக் கற்றல்",
        "Zero" to "பூஜ்யம்",
        "One" to "ஒன்று",
        "Two" to "இரண்டு",
        "Three" to "மூன்று",
        "Four" to "நான்கு",
        "Five" to "ஐந்து",
        "Six" to "ஆறு",
        "Seven" to "ஏழு",
        "Eight" to "எட்டு",
        "Nine" to "ஒன்பது",
        "Ten" to "பத்து",

        // Shapes
        "Shapes & Figures" to "வடிவங்கள்",
        "Tap a shape to explore!" to "ஆராய ஒரு வடிவத்தைத் தொடுங்கள்!",
        "Real World Examples:" to "உண்மை உலக உதாரணங்கள்:",
        "Select a Shape:" to "ஒரு வடிவத்தைத் தேர்ந்தெடுக்கவும்:",
        "Play Shape Catch Game 🎮" to "வடிவ விளையாட்டு 🎮",
        "Circle" to "வட்டம்",
        "Square" to "சதுரம்",
        "Triangle" to "முக்கோணம்",
        "Star" to "நட்சத்திரம்",
        "Heart" to "இதயம்",
        "Rectangle" to "செவ்வகம்",
        "Oval" to "நீள்வட்டம்",
        "Diamond" to "சாய் சதுரம்",

        // Colors
        "World of Colors 🎨" to "வண்ணங்களின் உலகம் 🎨",
        "Tap colors & mix them!" to "வண்ணங்களைத் தொட்டு கலக்கவும்!",
        "Things with this color:" to "இந்த வண்ணத்தில் உள்ளவை:",
        "Magic Color Mixer ✨" to "மேஜிக் கலர் மிக்சர் ✨",
        "Result:" to "முடிவு:",
        "Pick a Color:" to "ஒரு வண்ணத்தைத் தேர்ந்தெடுக்கவும்:",
        "Play Color Balloon Game 🎈" to "வண்ண பலூன் விளையாட்டு 🎈",
        "Red" to "சிவப்பு",
        "Blue" to "நீலம்",
        "Yellow" to "மஞ்சள்",
        "Green" to "பச்சை",
        "Orange" to "ஆரஞ்சு",
        "Purple" to "ஊதா",
        "Pink" to "இளஞ்சிவப்பு",
        "Brown" to "பழுப்பு",

        // Fruits & Veggies
        "Fruits & Veggies 🍎🥦" to "பழங்கள் & காய்கறிகள் 🍎🥦",
        "Yummy & Healthy Food!" to "சுவையான & ஆரோக்கியமான உணவு!",
        "Health Fun Fact:" to "ஆரோக்கிய குறிப்பு:",
        "All 🍎🥦" to "எல்லாம் 🍎🥦",
        "Fruits 🍎" to "பழங்கள் 🍎",
        "Veggies 🥦" to "காய்கறிகள் 🥦",
        "Play Fruit Pop Game 🫧" to "பழ பலூன் விளையாட்டு 🫧",
        "Apple" to "ஆப்பிள்",
        "Banana" to "வாழைப்பழம்",
        "Broccoli" to "புரோக்கோலி",
        "Carrot" to "கேரட்",
        "Strawberry" to "ஸ்ட்ராபெர்ரி",
        "Corn" to "சோளம்",
        "Watermelon" to "தர்பூசணி",
        "Grapes" to "திராட்சை",
        "Tomato" to "தக்காளி",
        "Pumpkin" to "பூசணிக்காய்",
        "Pineapple" to "அன்னாசி",

        // Quiz
        "Question 1 / 10" to "கேள்வி 1 / 10",
        "What is this?" to "இது என்ன?",
        "Correct! Great Job! ⭐ +10" to "சரி! சிறந்த வேலை! ⭐ +10",
        "Try Again! You can do it! 💪" to "மீண்டும் முயற்சிக்கவும்! 💪",
        "Next Question ->" to "அடுத்த கேள்வி ->",

        // Dashboard
        "Parent Dashboard" to "பெற்றோர் டாஷ்போர்டு",
        "Overview" to "மேலோட்டம்",
        "Total Points" to "மொத்த புள்ளிகள்",
        "Lessons" to "பாடங்கள்",
        "Time" to "நேரம்",
        "Weekly Progress" to "வாராந்திர முன்னேற்றம்",
        "Subject Performance" to "பாடம் முன்னேற்றம்",
        "Child's Profile" to "குழந்தையின் சுயவிவரம்",
        "Child's Name" to "குழந்தையின் பெயர்",
        "Age" to "வயது",
        "Save Profile" to "சுயவிவரத்தைச் சேமிக்கவும்",
        "Switch Child ▼" to "குழந்தையை மாற்றவும் ▼",

        // Songs & Stories
        "Rhymes & Songs 🎵" to "ரைம்கள் & பாடல்கள் 🎵",
        "Sing & learn together!" to "ஒன்றாகப் பாடி மகிழுங்கள்!",
        "Play & Sing 🎵" to "பாடி மகிழுங்கள் 🎵",
        "Pause Song" to "பாட்டை நிறுத்து",
        "📜 Sing-Along Lyrics" to "📜 பாட்டின் வரிகள்",
        "Twinkle Twinkle Little Star" to "டுவிங்கிள் டுவிங்கிள் லிட்டில் ஸ்டார்",
        "The Wheels on the Bus" to "தி வீல்ஸ் ஆன் தி பஸ்",
        "Old MacDonald Had a Farm" to "ஓல்ட் மெக்டொனால்ட் பார்ம்",
        "Stories & Tales 📚" to "கதைகள் 📚",
        "Read, Listen & Learn Morals!" to "படித்து, கேட்டு நீதி கற்றுக்கொள்ளுங்கள்!",
        "Listen to Story 🎧" to "கதையைக் கேளுங்கள் 🎧",
        "Pause Story" to "கதையை நிறுத்து",
        "Moral of the Story:" to "கதையின் நீதி:",
        "📖 Story Text" to "📖 கதை வரிகள்",
        "The Tortoise and the Hare" to "ஆமையும் முயலும்",
        "The Boy Who Cried Wolf" to "பொய் சொன்ன மேய்ப்பன்",
        "The Thirsty Crow" to "தாகமுள்ள காகம்"
    )

    private val hindiMap = mapOf(
        "Hello, Little Star!" to "नमस्ते, छोटे सितारे!",
        "Ready to learn today?" to "आज सीखने के लिए तैयार हैं?",
        "Your Learning Progress" to "आपकी सीखने की प्रगति",
        "⭐ Great Job!" to "⭐ बहुत बढ़िया!",
        "Great Job!" to "बहुत बढ़िया!",
        "Learn" to "सीखें",
        "(Letters & Numbers)" to "(अक्षर और संख्याएं)",
        "Play" to "खेलें",
        "Fun Games" to "मजेदार खेल",
        "Sing" to "गाएं",
        "Rhymes & Songs" to "कविताएं और गीत",
        "Stories" to "कहानियां",
        "Read & Enjoy" to "पढ़ें और आनंद लें",
        "Today's Challenge" to "आज की चुनौती",
        "Complete Tasks" to "कार्य पूरा करें",
        "Home" to "होम",
        "My Learning" to "मेरी सीख",
        "Profile" to "प्रोफ़ाइल",

        "Let's Learn!" to "आइए सीखें!",
        "Tap on a category" to "किसी श्रेणी पर टैप करें",
        "ABC Letters" to "अंग्रेजी वर्णमाला",
        "Tamil Letters" to "तमिल वर्णमाला",
        "123 Numbers" to "123 संख्याएं",
        "Shapes" to "आकृतियां",
        "Colors" to "रंग",
        "Fruits & Veggies" to "फल और सब्जियां",
        "Animals" to "जानवर",
        "Body Parts" to "शरीर के अंग",

        "Rhymes & Songs 🎵" to "कविताएं और गीत 🎵",
        "Sing & learn together!" to "साथ मिलकर गाएं!",
        "Play & Sing 🎵" to "गाएं 🎵",
        "Pause Song" to "रोकें",
        "📜 Sing-Along Lyrics" to "📜 गीत के बोल",
        "Twinkle Twinkle Little Star" to "ट्विंकल ट्विंकल लिटिल स्टार",
        "The Wheels on the Bus" to "द व्हील्स ऑन द बस",
        "Old MacDonald Had a Farm" to "ओल्ड मैकडॉनल्ड का फार्म",
        "Stories & Tales 📚" to "कहानियां 📚",
        "Read, Listen & Learn Morals!" to "पढ़ें, सुनें और सीखें!",
        "Listen to Story 🎧" to "कहानी सुनें 🎧",
        "Pause Story" to "कहानी रोकें",
        "Moral of the Story:" to "कहानी की सीख:",
        "📖 Story Text" to "📖 कहानी के शब्द",
        "The Tortoise and the Hare" to "कछुआ और खरगोश",
        "The Boy Who Cried Wolf" to "झूठा चरवाहा",
        "The Thirsty Crow" to "प्यासा कौआ"
    )

    fun translate(text: String, targetLang: String): String {
        if (targetLang == "English" || text.isBlank()) return text

        if (text.startsWith("Hello, ")) {
            val name = text.removePrefix("Hello, ").removeSuffix("!")
            return if (targetLang == "Tamil") "வணக்கம், $name!" else "नमस्ते, $name!"
        }

        return when (targetLang) {
            "Tamil" -> tamilMap[text] ?: text
            "Hindi" -> hindiMap[text] ?: text
            else -> text
        }
    }
}
