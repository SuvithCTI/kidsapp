package com.example.kidsapp.utils

import java.util.Locale

object LocalTranslator {

    fun getLocale(language: String): Locale {
        return when (language) {
            "Tamil" -> Locale("ta", "IN")
            "Hindi" -> Locale("hi", "IN")
            else -> Locale.US
        }
    }

    fun cleanTextForSpeech(text: String): String {
        // Remove emoji Unicode symbols while keeping script letters, numbers, and basic punctuation
        return text.replace(Regex("[\\p{So}\\p{Cn}\\p{Cs}]"), "")
            .replace(Regex("[^\\p{L}\\p{N}\\s,\\.!\\?]"), "")
            .trim()
    }

    private val tamilMap = mapOf(
        // Home & General
        "Hello, Little Star!" to "வணக்கம், லிட்டில் ஸ்டார்!",
        "Hello," to "வணக்கம்,",
        "Little Star" to "லிட்டில் ஸ்டார்",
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
        "Settings" to "அமைப்புகள்",

        // Avatar & Onboarding
        "Choose Your Avatar" to "உங்கள் அவதாரை தேர்வு செய்யவும்",
        "Pick a character you like!" to "உங்களுக்கு பிடித்த கதாபாத்திரத்தை தேர்வு செய்யவும்!",
        "Enter your name" to "உங்கள் பெயரை உள்ளிடவும்",
        "Continue" to "தொடரவும்",
        "Choose Your Language" to "மொழியைத் தேர்ந்தெடுக்கவும்",
        "Select a language to continue" to "தொடர ஒரு மொழியைத் தேர்ந்தெடுக்கவும்",
        "Photo" to "புகைப்படம்",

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

        // Alphabets & Letters
        "ABC Alphabets" to "ஆங்கில எழுத்துக்கள்",
        "English Letters Video & Learn" to "ஆங்கில எழுத்துக்கள் வீடியோ & கற்றல்",
        "English Letters (A - Z)" to "ஆங்கில எழுத்துக்கள் (A - Z)",
        "Take ABC Quiz 🎯" to "ஆங்கில வினாடி வினா 🎯",
        "Take Tamil Quiz 🎯" to "தமிழ் வினாடி வினா 🎯",
        "Replay" to "மீண்டும் இயக்கு",
        "Pause" to "நிறுத்து",
        "Tamil Alphabets & Learn" to "தமிழ் எழுத்துக்கள் & கற்றல்",
        "உயிர் எழுத்துக்கள்" to "உயிர் எழுத்துக்கள்",
        "மெய் எழுத்துக்கள்" to "மெய் எழுத்துக்கள்",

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
        "Number" to "எண்",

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
        "0 Sides (Round & Smooth)" to "0 பக்கங்கள் (வட்டவடிவம்)",
        "4 Equal Sides" to "4 சம பக்கங்கள்",
        "3 Sides & 3 Corners" to "3 பக்கங்கள் & 3 மூலைகள்",
        "5 Points" to "5 முனைகள்",
        "Curved & Pointed" to "வளைந்த & கூர்மையான",
        "4 Sides (2 Long, 2 Short)" to "4 பக்கங்கள் (2 நீளம், 2 அகலம்)",
        "0 Sides (Elongated Circle)" to "0 பக்கங்கள் (நீள்வட்டம்)",
        "4 Slanted Sides" to "4 சாய்வு பக்கங்கள்",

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
        "All" to "எல்லாம்",
        "Fruits 🍎" to "பழங்கள் 🍎",
        "Fruits" to "பழங்கள்",
        "Fruit" to "பழம்",
        "Veggies 🥦" to "காய்கறிகள் 🥦",
        "Vegetable" to "காய்கறி",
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

        // Animals
        "Animals & Sounds 🐶🦁" to "விலங்குகள் & ஒலிகள் 🐶🦁",
        "Learn animal names & sounds!" to "விலங்கு பெயர்கள் & ஒலிகளைக் கற்றுக் கொள்ளுங்கள்!",
        "Lion" to "சிங்கம்",
        "Dog" to "நாய்",
        "Cat" to "பூனை",
        "Elephant" to "யானை",
        "Monkey" to "குரங்கு",
        "Frog" to "தவளை",
        "Cow" to "பசு",
        "Duck" to "வாத்து",
        "Bear" to "கரடி",
        "Tiger" to "புலி",
        "Wild" to "காட்டு விலங்கு",
        "Pet" to "செல்லப்பிராணி",
        "Farm" to "பண்ணை விலங்கு",
        "Sound:" to "ஒலி:",
        "Fun Fact:" to "சுவாரஸ்யமான உண்மை:",

        // Body Parts
        "My Body Parts 🖐️👁️" to "எனது உடல் உறுப்புகள் 🖐️👁️",
        "Learn body parts & functions!" to "உடல் உறுப்புகள் & செயல்பாடுகளைக் கற்றுக் கொள்ளுங்கள்!",
        "Eyes" to "கண்கள்",
        "Nose" to "மூக்கு",
        "Mouth" to "வாய்",
        "Ear" to "காது",
        "Hand" to "கை",
        "Foot" to "கால்",
        "Brain" to "மூளை",
        "Tooth" to "பல்",
        "Hair" to "முடி",
        "Where is the..." to "எங்கே இருக்கிறது...",

        // Games Hub & Mini Games
        "Games Hub 🎮" to "விளையாட்டுகள் 🎮",
        "Play & Win Stars!" to "விளையாடி நட்சத்திரங்களை வெல்லுங்கள்!",
        "Memory Match" to "நினைவக விளையாட்டு",
        "Flip & match emoji pairs!" to "ஜோடிகளைப் பொருத்துங்கள்!",
        "Kids Piano" to "குழந்தைகள் பியானோ",
        "Play tunes & music notes!" to "இசை குறிப்புகளை வாசியுங்கள்!",
        "Math Addition" to "கணித கூட்டல்",
        "Solve fun math sums!" to "கூட்டல் கணக்குகளைத் தீருங்கள்!",
        "Color Balloon Pop" to "வண்ண பலூன் உடைத்தல்",
        "Pop target colored balloons!" to "குறிப்பிட்ட வண்ண பலூன்களை உடைக்கவும்!",
        "Shape Catcher" to "வடிவங்களைப் பிடித்தல்",
        "Catch matching falling shapes!" to "விழும் வடிவங்களைப் பிடியுங்கள்!",
        "Whack-an-Animal" to "விலங்குகளைத் தட்டுங்கள்",
        "Whack the hiding animals!" to "மறைந்திருக்கும் விலங்குகளைத் தட்டுங்கள்!",
        "Score Points:" to "புள்ளிகள்:",
        "YOU WON!" to "நீங்கள் வென்றுவிட்டீர்கள்!",
        "Play Again 🔄" to "மீண்டும் விளையாடு 🔄",
        "Find: " to "கண்டுபிடி: ",
        "Catch: " to "பிடி: ",
        "Math Numbers ➕🔢" to "கணித எண்கள் ➕🔢",
        "Solve simple addition!" to "எளிய கூட்டல் கணக்குகளைத் தீருங்கள்!",
        "What is the sum?" to "கூட்டல் பலன் என்ன?",
        "Notes Played:" to "வாசித்த குறிப்புகள்:",
        "Easy Tunes to Play:" to "எளிதான பாடல்கள்:",

        // Quiz
        "Question 1 / 10" to "கேள்வி 1 / 10",
        "What is this?" to "இது என்ன?",
        "Correct! Great Job! ⭐ +10" to "சரி! சிறந்த வேலை! ⭐ +10",
        "Try Again! You can do it! 💪" to "மீண்டும் முயற்சிக்கவும்! 💪",
        "Next Question ->" to "அடுத்த கேள்வி ->",
        "Correct! ⭐ +10" to "சரி! ⭐ +10",
        "Try again! 💪" to "மீண்டும் முயற்சிக்கவும்! 💪",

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
        "Saved! ✅" to "சேமிக்கப்பட்டது! ✅",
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
        // Home & General
        "Hello, Little Star!" to "नमस्ते, छोटे सितारे!",
        "Hello," to "नमस्ते,",
        "Little Star" to "छोटे सितारे",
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
        "Settings" to "सेटिंग्स",

        // Avatar & Onboarding
        "Choose Your Avatar" to "अपना अवतार चुनें",
        "Pick a character you like!" to "अपनी पसंद का पात्र चुनें!",
        "Enter your name" to "अपना नाम दर्ज करें",
        "Continue" to "आगे बढ़ें",
        "Choose Your Language" to "अपनी भाषा चुनें",
        "Select a language to continue" to "आगे बढ़ने के लिए भाषा चुनें",
        "Photo" to "फोटो",

        // Learn Categories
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

        // Alphabets & Letters
        "ABC Alphabets" to "अंग्रेजी वर्णमाला",
        "English Letters Video & Learn" to "अंग्रेजी अक्षर वीडियो और सीखें",
        "English Letters (A - Z)" to "अंग्रेजी अक्षर (A - Z)",
        "Take ABC Quiz 🎯" to "अंग्रेजी क्विज़ 🎯",
        "Take Tamil Quiz 🎯" to "तमिल क्विज़ 🎯",
        "Replay" to "फिर से चलाएं",
        "Pause" to "रोकें",
        "Tamil Alphabets & Learn" to "तमिल वर्णमाला और सीखें",

        // Numbers
        "Learn Numbers" to "संख्याएं सीखें",
        "Zero" to "शून्य",
        "One" to "एक",
        "Two" to "दो",
        "Three" to "तीन",
        "Four" to "चार",
        "Five" to "पांच",
        "Six" to "छह",
        "Seven" to "सात",
        "Eight" to "आठ",
        "Nine" to "नौ",
        "Ten" to "दस",
        "Number" to "संख्या",

        // Shapes
        "Shapes & Figures" to "आकृतियां",
        "Tap a shape to explore!" to "सीखने के लिए किसी आकृति पर टैप करें!",
        "Real World Examples:" to "वास्तविक दुनिया के उदाहरण:",
        "Select a Shape:" to "एक आकृति चुनें:",
        "Play Shape Catch Game 🎮" to "आकृति खेलें 🎮",
        "Circle" to "वृत्त",
        "Square" to "वर्ग",
        "Triangle" to "त्रिभुज",
        "Star" to "तारा",
        "Heart" to "दिल",
        "Rectangle" to "आयत",
        "Oval" to "अंडाकार",
        "Diamond" to "हीरा",

        // Colors
        "World of Colors 🎨" to "रंगों की दुनिया 🎨",
        "Tap colors & mix them!" to "रंगों को मिलाकर देखें!",
        "Things with this color:" to "इस रंग की चीजें:",
        "Magic Color Mixer ✨" to "जादुई कलर मिक्सर ✨",
        "Result:" to "परिणाम:",
        "Pick a Color:" to "एक रंग चुनें:",
        "Play Color Balloon Game 🎈" to "रंगीन गुब्बारा खेल 🎈",
        "Red" to "लाल",
        "Blue" to "नीला",
        "Yellow" to "पीला",
        "Green" to "हरा",
        "Orange" to "संतरी",
        "Purple" to "बैंगनी",
        "Pink" to "गुलाबी",
        "Brown" to "भूरा",

        // Fruits & Veggies
        "Fruits & Veggies 🍎🥦" to "फल और सब्जियां 🍎🥦",
        "Yummy & Healthy Food!" to "स्वादिष्ट और स्वस्थ भोजन!",
        "Health Fun Fact:" to "स्वास्थ्य संबंधी तथ्य:",
        "All 🍎🥦" to "सभी 🍎🥦",
        "All" to "सभी",
        "Fruits 🍎" to "फल 🍎",
        "Fruits" to "फल",
        "Fruit" to "फल",
        "Veggies 🥦" to "सब्जियां 🥦",
        "Vegetable" to "सब्जी",
        "Play Fruit Pop Game 🫧" to "फल गेम 🫧",
        "Apple" to "सेब",
        "Banana" to "केला",
        "Broccoli" to "ब्रोकोली",
        "Carrot" to "गाजर",
        "Strawberry" to "स्ट्रॉबेरी",
        "Corn" to "मक्का",
        "Watermelon" to "तरबूज",
        "Grapes" to "अंगूर",
        "Tomato" to "टमाटर",
        "Pumpkin" to "कद्दू",
        "Pineapple" to "अनन्नास",

        // Animals
        "Animals & Sounds 🐶🦁" to "जानवर और आवाजें 🐶🦁",
        "Learn animal names & sounds!" to "जानवरों के नाम और आवाजें सीखें!",
        "Lion" to "शेर",
        "Dog" to "कुत्ता",
        "Cat" to "बिल्ली",
        "Elephant" to "हाथी",
        "Monkey" to "बंदर",
        "Frog" to "मेंढक",
        "Cow" to "गाय",
        "Duck" to "बतख",
        "Bear" to "भालू",
        "Tiger" to "बाघ",
        "Wild" to "जंगली",
        "Pet" to "पालतू",
        "Farm" to "फार्म",

        // Body Parts
        "My Body Parts 🖐️👁️" to "शरीर के अंग 🖐️👁️",
        "Learn body parts & functions!" to "शरीर के अंग और उनके कार्य सीखें!",
        "Eyes" to "आंखें",
        "Nose" to "नाक",
        "Mouth" to "मुंह",
        "Ear" to "कान",
        "Hand" to "हाथ",
        "Foot" to "पैर",
        "Brain" to "दिमाग",
        "Tooth" to "दांत",
        "Hair" to "बाल",
        "Where is the..." to "कहाँ है...",

        // Games Hub & Mini Games
        "Games Hub 🎮" to "गेम्स हब 🎮",
        "Play & Win Stars!" to "खेलें और सितारे जीतें!",
        "Memory Match" to "मेमोरी मैच",
        "Flip & match emoji pairs!" to "जोड़े मिलाएं!",
        "Kids Piano" to "बच्चों का पियानो",
        "Play tunes & music notes!" to "संगीत बजाएं!",
        "Math Addition" to "गणित जोड़",
        "Solve fun math sums!" to "गणित के सवाल हल करें!",
        "Color Balloon Pop" to "कलर बैलून पॉप",
        "Pop target colored balloons!" to "गुब्बारे फोड़ें!",
        "Shape Catcher" to "आकृति कैचर",
        "Catch matching falling shapes!" to "आकृतियां पकड़ें!",
        "Whack-an-Animal" to "जानवर गेम",
        "Whack the hiding animals!" to "छिपे हुए जानवरों पर टैप करें!",
        "Score Points:" to "अंक:",
        "YOU WON!" to "आप जीत गए!",
        "Play Again 🔄" to "फिर से खेलें 🔄",
        "Find: " to "ढूंढें: ",
        "Catch: " to "पकड़ें: ",
        "Math Numbers ➕🔢" to "गणित संख्याएं ➕🔢",
        "Solve simple addition!" to "आसान जोड़ हल करें!",
        "What is the sum?" to "जोड़ क्या है?",

        // Quiz
        "Question 1 / 10" to "प्रश्न 1 / 10",
        "What is this?" to "यह क्या है?",
        "Correct! Great Job! ⭐ +10" to "सही! बहुत बढ़िया! ⭐ +10",
        "Try Again! You can do it! 💪" to "फिर से प्रयास करें! 💪",
        "Next Question ->" to "अगला प्रश्न ->",

        // Songs & Stories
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

        val map = if (targetLang == "Tamil") tamilMap else hindiMap
        
        // Check exact match first
        map[text]?.let { return it }

        // Handle dynamic "Hello, <Name>!"
        if (text.startsWith("Hello, ")) {
            val name = text.removePrefix("Hello, ").removeSuffix("!").trim()
            val translatedName = map[name] ?: name
            return if (targetLang == "Tamil") "வணக்கம், $translatedName!" else "नमस्ते, $translatedName!"
        }

        // Handle "Number X"
        if (text.startsWith("Number ")) {
            val numStr = text.removePrefix("Number ").trim()
            val translatedWord = map[numStr] ?: numStr
            return if (targetLang == "Tamil") "எண் $translatedWord" else "संख्या $translatedWord"
        }

        // Handle "Letter X"
        if (text.startsWith("Letter ")) {
            val letterStr = text.removePrefix("Letter ").trim()
            return if (targetLang == "Tamil") "எழுத்து $letterStr" else "अक्षर $letterStr"
        }

        return text
    }
}
