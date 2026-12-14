package com.example.pokepet

data class EvolutionStage(
    val stageName: String,
    val englishTitle: String,
    val requiredDays: Int,
    val spriteUrl: String, // 內建官方動態 Sprite，可隨時被自訂圖片覆蓋
    val signatureSkill: String,
    val primaryColorHex: Long
)

data class PokemonLine(
    val id: String,
    val lineTitle: String,
    val description: String,
    val stages: List<EvolutionStage>
)

object PokemonRepository {
    // 預設使用 PokeAPI 動態圖庫（支援透明背景動圖），也支援手機相簿上傳覆蓋
    private fun animatedUrl(dexId: Int) =
        "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/versions/generation-v/black-white/animated/$dexId.gif"

    private fun shinyAnimatedUrl(dexId: Int) =
        "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/versions/generation-v/black-white/animated/shiny/$dexId.gif"

    private fun officialUrl(dexId: Int) =
        "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/$dexId.png"

    val allLines = listOf(
        PokemonLine(
            id = "lucario",
            lineTitle = "波導夥伴",
            description = "她正在陪妳。拖曳可移動，點額頭感應波導。",
            stages = listOf(
                EvolutionStage("利歐路", "Riolu", 0, animatedUrl(447), "發勁波導", 0xFF64B5F6),
                EvolutionStage("路卡利歐", "Lucario", 3, animatedUrl(448), "波導彈", 0xFF42A5F5)
            )
        ),
        PokemonLine(
            id = "cinderace",
            lineTitle = "活力火兔",
            description = "精力充沛地陪在妳身邊，最喜歡在螢幕上跑跳！",
            stages = listOf(
                EvolutionStage("炎兔兒", "Scorbunny", 0, officialUrl(813), "火花衝刺", 0xFFFF8A65),
                EvolutionStage("騰蹴小兔", "Raboot", 2, officialUrl(814), "二連踢", 0xFFFF7043),
                EvolutionStage("閃焰王牌", "Cinderace", 5, officialUrl(815), "火焰球", 0xFFFF5722)
            )
        ),
        PokemonLine(
            id = "gardevoir",
            lineTitle = "心靈守護者",
            description = "安靜地感受妳的心情，隨時準備為妳應援。",
            stages = listOf(
                EvolutionStage("拉魯拉絲", "Ralts", 0, animatedUrl(280), "念力微光", 0xFF81C784),
                EvolutionStage("奇魯莉安", "Kirlia", 2, animatedUrl(281), "魔法葉", 0xFF66BB6A),
                EvolutionStage("沙奈朵", "Gardevoir", 5, animatedUrl(282), "精神強念", 0xFFA5D6A7)
            )
        ),
        PokemonLine(
            id = "mew",
            lineTitle = "幻之星光喵",
            description = "輕飄飄地懸浮在螢幕角落，好奇地看著妳的一舉一動。",
            stages = listOf(
                EvolutionStage("夢幻", "Mew", 0, animatedUrl(151), "星光守護", 0xFFF48FB1),
                EvolutionStage("異色夢幻", "Shiny Mew", 4, shinyAnimatedUrl(151), "幻象星河", 0xFF4DD0E1)
            )
        ),
        PokemonLine(
            id = "milotic",
            lineTitle = "慈愛水精靈",
            description = "從純樸的小魚蛻變為世上最美麗的寶可夢。",
            stages = listOf(
                EvolutionStage("醜醜魚", "Feebas", 0, animatedUrl(349), "水濺躍", 0xFFBCAAA4),
                EvolutionStage("美納斯", "Milotic", 3, animatedUrl(350), "水砲祈福", 0xFFF8BBD0)
            )
        )
    )
}
