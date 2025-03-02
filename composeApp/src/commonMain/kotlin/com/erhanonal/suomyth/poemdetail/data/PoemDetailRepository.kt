package com.erhanonal.suomyth.poemdetail.data

import com.erhanonal.suomyth.poemdetail.domain.PoemDetailModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import suomyth.composeapp.generated.resources.Res
import suomyth.composeapp.generated.resources.kantele

class PoemDetailRepository {

    fun getPoemDetail(id: String): Flow<PoemDetailModel> = flow {
        val poemDetail = when (id) {
            "1" -> PoemDetailModel(
                name = "Väinämöinen",
                content = """
                Väinämöinen, the eternal sage, is one of the most revered figures in Finnish mythology. He is depicted as a wise and powerful old bard, a demigod born from the cosmic waters before the world itself was fully formed. His birth was long and arduous, stretching over centuries as he floated in the endless sea before finally reaching solid ground.

                Gifted with supernatural wisdom and an enchanting voice, Väinämöinen was the first great singer, whose songs could shape reality itself. His words had the power to raise mountains, calm raging storms, and command both nature and men alike. With his golden kantele, an instrument crafted from the jawbone of a giant pike and the hair of a maiden, he played melodies so beautiful that even the animals of the forest gathered to listen.

                Väinämöinen was not merely a musician but a central force in the shaping of the world. He guided the creation of the heavens and the earth, and he taught mankind the arts of magic and song. Yet despite his wisdom and abilities, he often found himself at odds with fate. His quest to marry the fair maiden Aino ended in sorrow when she chose to drown herself rather than submit to his will. He also played a key role in the forging of the mythical Sampo, a magical artifact that brought prosperity to its owner, though its fate remained a tragic one.

                In the final chapters of the Kalevala, Väinämöinen, realizing that his time had come to an end, built a grand boat and sailed away into the unknown. He left behind a promise—that if Finland ever needed him again, he would return. Some believe he still waits beyond the horizon, ready to come back when the world calls for his wisdom once more.
                """,
                image = Res.drawable.kantele
            )

            "2" -> PoemDetailModel(
                name = "Lemminkäinen",
                content = """
                Lemminkäinen, the bold and passionate adventurer, is a warrior with a heart full of fire and an insatiable thirst for adventure. He is both a lover and a fighter, known for his dashing good looks, unbreakable spirit, and reckless nature. A hero whose fate is marked by tragedy and triumph, Lemminkäinen is often compared to figures like Achilles or Siegfried from other European mythologies.

                His greatest adventure took him to Pohjola, the land of the sorceress Louhi, where he sought to win the hand of the maiden of the North. However, to prove his worth, he was given impossible tasks—tasks meant to break or kill him. He had to hunt the great black swan of Tuonela, the realm of the dead, but in his arrogance, he ignored the warnings of his mother, who foresaw disaster. As he attempted to capture the swan, a blind shepherd struck him down with a poisoned reed, and his body was cast into the river of the underworld.

                For a long time, Lemminkäinen lay in pieces at the bottom of Tuonela, forgotten by all except his mother. She, refusing to let fate claim her son, embarked on a perilous journey to retrieve him. With great effort, she gathered the pieces of his shattered body and stitched him back together. She sang powerful spells to breathe life back into him, and miraculously, he awoke.

                This experience changed him forever. Though still brash, he became a more cautious and thoughtful warrior. His story reflects themes of overconfidence, the power of maternal love, and the fragility of life. Though he survived the underworld, he never truly escaped the shadow of fate.
                """,
                image = Res.drawable.kantele
            )

            "3" -> PoemDetailModel(
                name = "Ilmarinen",
                content = """
                Ilmarinen, the celestial blacksmith, is the great artificer of the Kalevala, a master craftsman capable of forging wonders beyond imagination. He is responsible for creating the legendary Sampo, a magical mill that could produce endless prosperity, food, and wealth.

                Though a skilled and intelligent smith, Ilmarinen's life was filled with hardship. He was one of the heroes who traveled to Pohjola to claim the Sampo, but after it was forged, it was taken by Louhi, the ruler of the North. He later joined Väinämöinen in a quest to reclaim it, leading to an epic battle at sea. The Sampo was shattered, and though its pieces fell into the ocean, it was said that they brought prosperity to Finland.

                Ilmarinen also suffered personal losses. He once forged a wife of gold and silver, but she was lifeless, unable to love him. His tale is one of perseverance, ingenuity, and the limits of human ambition. Despite his achievements, he remained a tragic figure—able to create marvels, but never truly able to shape his own destiny.
                """,
                image = Res.drawable.kantele
            )

            "4" -> PoemDetailModel(
                name = "Louhi",
                content = """
                Louhi, the dark sorceress of Pohjola, is one of the most formidable figures in Finnish mythology. A powerful and cunning ruler, she is often depicted as an old woman with immense magical abilities, able to control the winds, cast deadly spells, and shape-shift into monstrous forms.

                She is the main antagonist of the Kalevala, standing against Väinämöinen, Ilmarinen, and Lemminkäinen. She is the guardian of the Sampo, a source of endless prosperity, and refuses to part with it. When the heroes of Kalevala try to steal it, she unleashes all her might against them, sending storms, monsters, and entire armies to stop them.

                In one of the most dramatic scenes in the Kalevala, Louhi, enraged by the theft of the Sampo, turns into a giant bird and attacks the heroes at sea. She nearly claims victory, but in the chaos, the Sampo is shattered, and its magic is lost.

                Despite her role as a villain, Louhi is not purely evil. She is a protector of her land, a ruler who uses her power to defend what she believes is rightfully hers. Some even see her as a tragic figure—a woman trying to hold on to her kingdom in a world ruled by men and warriors.
                """,
                image = Res.drawable.kantele
            )

            "5" -> PoemDetailModel(
                name = "Kullervo",
                content = """
                Kullervo is one of the most tragic figures in Finnish mythology. Born into misfortune, he was a child cursed from the beginning. His family was slaughtered, and he was sold into slavery, where he suffered immense cruelty.

                His life was filled with rage and sorrow. He possessed great strength, but he was also wild and uncontrollable. In one of the most heartbreaking moments of the Kalevala, he unknowingly seduces his own lost sister. When they realize the truth, she takes her own life in despair. Overcome with grief and fury, Kullervo swears vengeance on the world that has wronged him.

                He ultimately dies by his own sword, unable to find peace in life. His story is one of pain, vengeance, and the inescapability of fate. Some see him as a tragic hero, others as a cautionary tale of unchecked rage.
                """,
                image = Res.drawable.kantele
            )

            else -> PoemDetailModel(
                name = "Unknown Poem",
                content = "This poem does not exist in our database.",
                image = Res.drawable.kantele
            )
        }
        emit(poemDetail)
    }
}
