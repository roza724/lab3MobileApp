
// kotlinc test4.kt -include-runtime -d test4.jar
// java -jar test4.jar

import kotlin.random.Random

open class Game(
    val name: String,
    var health: Int=100,
    var atakaMax: Int=100,
    var zahystMax: Int=100
) {
    fun f_ataka(): Int=Random.nextInt(0, atakaMax +1)
    fun f_zahyst(): Int=Random.nextInt(0, zahystMax +1)
}

class Hero(name: String):Game(name)
class Dragon(name: String="Гоша"):Game(name)

fun main() {
    print("enter the name of the hero: ")
    val heroName=readLine() ?: "Герой"
    val hero=Hero(heroName)
    val dragon=Dragon()

    var round=1

    while (hero.health>0 && dragon.health>0) {
        println("\nРаунд $round")

        println("Обери дію: 1 - атака, 2 - захист")
        val heroChoice=readLine()?.toIntOrNull() ?:1

        val dragonChoice=Random.nextInt(1, 3)

        val heroAttack=hero.f_ataka()
        val heroDefense=hero.f_zahyst()
        val dragonAttack=dragon.f_ataka()
        val dragonDefense=dragon.f_zahyst()

        if (heroChoice==1 && dragonChoice==1) {
            println("${hero.name} атакує на $heroAttack")
            println("${dragon.name} атакує на $dragonAttack")
            if (heroAttack == dragonAttack) {
                hero.health -= dragonAttack / 2
                dragon.health -= heroAttack / 2
            } else if (heroAttack > dragonAttack) {
                dragon.health -= heroAttack
            } else {
                hero.health -= dragonAttack
            }
        } else if (heroChoice==1 && dragonChoice==2) {
            println("${hero.name} атакує на $heroAttack")
            println("${dragon.name} захищається на $dragonDefense")
            if (heroAttack>dragonDefense) {
                dragon.health-=(heroAttack - dragonDefense)
            } else {
                println("Атака відбита!")
            }
        } else if (heroChoice ==2 && dragonChoice == 1) {
            println("${hero.name} захищається на $heroDefense")
            println("${dragon.name} атакує на $dragonAttack")
            if (dragonAttack>heroDefense) {
                hero.health -= (dragonAttack - heroDefense)
            } else {
                println("Атака відбита!")
            }
        } else {
            println("${hero.name} захищається на $heroDefense")
            println("${dragon.name} захищається на $dragonDefense")
            println("Обидва захищаються. Нічия.")
        }

        println("Здоров'я ${hero.name}: ${hero.health}")
        println("Здоров'я ${dragon.name}: ${dragon.health}")

        round++
    }

    if (hero.health<=0 && dragon.health<=0) {
        println("Нічия! Обидва впали.")
    } else if (hero.health<=0) {
        println("Переміг дракон ${dragon.name}!")
    } else {
        println("Переміг герой ${hero.name}!")
    }
}
