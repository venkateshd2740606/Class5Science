package com.class5science.engine

import com.class5science.domain.model.ScienceCategory
import com.class5science.domain.model.ScienceLesson

object ScienceLessonBank {

    val all: List<ScienceLesson> = listOf(
        lesson(
            id = 1,
            title = "Plant Reproduction",
            category = ScienceCategory.LIFE,
            emoji = "🌸",
            stickerReward = "🌰",
            storyLines = listOf(
                "Plants reproduce through seeds, spores, or cuttings.",
                "Pollen from the male part fertilises the female part of a flower.",
                "Bees and butterflies help carry pollen between flowers.",
                "Fruits protect seeds and help them spread.",
                "Some plants like potatoes grow from stems called tubers.",
            ),
            quizQuestion = "What do bees help carry between flowers?",
            options = listOf("Pollen", "Rocks", "Metal", "Glass"),
            correctIndex = 0
        ),
        lesson(
            id = 2,
            title = "Animal Reproduction",
            category = ScienceCategory.LIFE,
            emoji = "🐣",
            stickerReward = "🦋",
            storyLines = listOf(
                "Animals reproduce to create young ones of their kind.",
                "Mammals like humans and dogs give birth to live young.",
                "Birds and reptiles lay eggs that hatch into babies.",
                "Frogs lay eggs in water that become tadpoles.",
                "Butterflies go through metamorphosis from caterpillar to adult.",
            ),
            quizQuestion = "How do birds reproduce?",
            options = listOf("By laying eggs", "By growing from seeds", "By splitting in two", "By melting"),
            correctIndex = 0
        ),
        lesson(
            id = 3,
            title = "Human Skeleton",
            category = ScienceCategory.LIFE,
            emoji = "🦴",
            stickerReward = "💀",
            storyLines = listOf(
                "The skeleton is the framework of bones inside your body.",
                "An adult human has 206 bones.",
                "The skull protects the brain; the spine supports the back.",
                "Joints like knees and elbows let bones move.",
                "Calcium in milk helps keep bones strong.",
            ),
            quizQuestion = "How many bones does an adult human have?",
            options = listOf("206", "50", "1000", "12"),
            correctIndex = 0
        ),
        lesson(
            id = 4,
            title = "Cells",
            category = ScienceCategory.LIFE,
            emoji = "🔬",
            stickerReward = "🧫",
            storyLines = listOf(
                "The cell is the smallest unit of life.",
                "All living things are made of one or more cells.",
                "Plant cells have a cell wall; animal cells do not.",
                "The nucleus controls what the cell does.",
                "Microscopes help scientists study tiny cells.",
            ),
            quizQuestion = "What is the smallest unit of life?",
            options = listOf("Cell", "Bone", "Organ", "Body"),
            correctIndex = 0
        ),
        lesson(
            id = 5,
            title = "Microorganisms",
            category = ScienceCategory.LIFE,
            emoji = "🦠",
            stickerReward = "🧫",
            storyLines = listOf(
                "Microorganisms are tiny living things seen only with a microscope.",
                "Bacteria and viruses are types of microorganisms.",
                "Some bacteria help make curd from milk.",
                "Germs can cause diseases — wash hands to stay safe.",
                "Yeast is a microorganism used to make bread rise.",
            ),
            quizQuestion = "Which microorganism helps make curd?",
            options = listOf("Bacteria", "Rocks", "Plastic", "Glass"),
            correctIndex = 0
        ),
        lesson(
            id = 6,
            title = "Food Preservation",
            category = ScienceCategory.LIFE,
            emoji = "🥫",
            stickerReward = "❄️",
            storyLines = listOf(
                "Food preservation stops food from spoiling quickly.",
                "Refrigeration slows the growth of bacteria.",
                "Drying, salting, and pickling preserve food for longer.",
                "Canning seals food in airtight containers.",
                "Preserved food helps us store food for months.",
            ),
            quizQuestion = "Why do we keep food in a refrigerator?",
            options = listOf("To slow spoilage", "To make it disappear", "To turn it into rock", "To add germs"),
            correctIndex = 0
        ),
        lesson(
            id = 7,
            title = "Fibres",
            category = ScienceCategory.PHYSICS,
            emoji = "🧶",
            stickerReward = "🧵",
            storyLines = listOf(
                "Natural fibres come from plants and animals.",
                "Synthetic fibres like nylon and polyester are made in factories.",
                "Fibres are spun into yarn and woven or knitted into fabric.",
                "Cotton absorbs sweat; nylon is strong and stretchy.",
                "Recycling old clothes reduces waste.",
            ),
            quizQuestion = "Which is a natural fibre?",
            options = listOf("Cotton", "Nylon", "Polyester", "Plastic"),
            correctIndex = 0
        ),
        lesson(
            id = 8,
            title = "Metals and Non-metals",
            category = ScienceCategory.PHYSICS,
            emoji = "⚗️",
            stickerReward = "🔩",
            storyLines = listOf(
                "Metals like iron, copper, and aluminium conduct heat and electricity.",
                "Non-metals like sulphur and carbon do not conduct electricity.",
                "Metals are usually shiny, hard, and malleable.",
                "Oxygen is a non-metal gas we breathe.",
                "Alloys mix metals — steel is iron mixed with carbon.",
            ),
            quizQuestion = "Which property do metals have?",
            options = listOf("Conduct electricity", "Cannot be shaped", "Always float on water", "Are always gases"),
            correctIndex = 0
        ),
        lesson(
            id = 9,
            title = "Coal and Petroleum",
            category = ScienceCategory.EARTH,
            emoji = "⛽",
            stickerReward = "🛢️",
            storyLines = listOf(
                "Coal and petroleum are fossil fuels formed over millions of years.",
                "Dead plants and animals were buried and turned into fuel.",
                "Coal is used in power plants to make electricity.",
                "Petroleum is refined into petrol, diesel, and kerosene.",
                "Fossil fuels are limited — we must use them wisely.",
            ),
            quizQuestion = "What are coal and petroleum?",
            options = listOf("Fossil fuels", "Types of fruit", "Living animals", "Fresh water"),
            correctIndex = 0
        ),
        lesson(
            id = 10,
            title = "Combustion",
            category = ScienceCategory.PHYSICS,
            emoji = "🔥",
            stickerReward = "🕯️",
            storyLines = listOf(
                "Combustion is burning when a substance reacts with oxygen.",
                "A candle burns because wax reacts with oxygen in air.",
                "Fire needs fuel, oxygen, and heat to keep burning.",
                "Smoke and carbon dioxide are produced during combustion.",
                "Never play with fire — it can cause serious burns.",
            ),
            quizQuestion = "What does fire need to keep burning?",
            options = listOf("Fuel, oxygen, and heat", "Only water", "Only ice", "Only darkness"),
            correctIndex = 0
        ),
        lesson(
            id = 11,
            title = "Conservation",
            category = ScienceCategory.EARTH,
            emoji = "🌳",
            stickerReward = "🐯",
            storyLines = listOf(
                "Conservation means protecting nature for future generations.",
                "Forests give us oxygen, wood, and homes for wildlife.",
                "National parks protect endangered animals like tigers.",
                "Planting trees helps fight climate change.",
                "Saving water and electricity are acts of conservation.",
            ),
            quizQuestion = "Why do we plant trees?",
            options = listOf("To protect the environment", "To waste water", "To cut all forests", "To pollute air"),
            correctIndex = 0
        ),
        lesson(
            id = 12,
            title = "Simple Machines",
            category = ScienceCategory.PHYSICS,
            emoji = "⚙️",
            stickerReward = "🔧",
            storyLines = listOf(
                "Simple machines make work easier with less effort.",
                "A lever helps lift heavy objects — like a see-saw.",
                "A pulley helps raise loads using a rope and wheel.",
                "An inclined plane is a ramp that reduces force needed.",
                "Wheels and axles are used in bicycles and cars.",
            ),
            quizQuestion = "What does a pulley help do?",
            options = listOf("Lift heavy loads", "Cook food", "Grow plants", "Make sound"),
            correctIndex = 0
        ),
    )

    fun byId(id: Int): ScienceLesson = all.first { it.id == id }

    fun byIndex(index: Int): ScienceLesson = all[index.coerceIn(0, all.lastIndex)]

    private fun lesson(
        id: Int,
        title: String,
        category: ScienceCategory,
        emoji: String,
        stickerReward: String,
        storyLines: List<String>,
        quizQuestion: String,
        options: List<String>,
        correctIndex: Int
    ): ScienceLesson = ScienceLesson(
        id = id,
        title = title,
        category = category,
        storyLines = storyLines,
        emoji = emoji,
        quizQuestion = quizQuestion,
        quizOptions = options,
        quizCorrectIndex = correctIndex,
        stickerReward = stickerReward
    )
}
