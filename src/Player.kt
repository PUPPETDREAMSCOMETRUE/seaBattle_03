import kotlin.collections.get
import kotlin.text.set

class Player (val name: String){
    private val _field: Array<CharArray> = Array(10) {
        CharArray(10) { '.'}
    }
    fun field(): Array<CharArray> = _field
    fun placeShip(row: Int, col: Int) {
        if (row in 0..9 && col in 0..9) {
            _field[row][col] = '#'
        }
    }
    private var _shots: Int = 0
    private var _hits: Int = 0
    val shots: Int
    get() = _shots
    val hits: Int
    get() = _hits
    fun registerShot(hit: Boolean) {
        _shots++
        if (hit) _hits++
    }
    fun accuracy(): Double =
        if (_shots == 0) 0.0 else _hits * 100.0 / _shots
    fun markShot(row: Int, col: Int, hit: Boolean) {
        if (row in 0..9 && col in 0..9) {
            _field[row][col] = if (hit) 'X' else 'O'
        }
    }
    fun reset() {
        _shots = 0
        _hits = 0
        shipsLeft = 20
        for (r in 0 until _field.size) {
            for (c in 0 until _field[r].size) {
                _field[r][c] = '.'
            }
        }
    }
    fun printStatus(){
        val currentAccuracy = String.format("%.1f", accuracy())
        println("Игрок $name: палуб осталось $shipsLeft, выстрелов $_shots, попадений $_hits, точность $currentAccuracy%")
    }
    }
    var shipsLeft: Int = 20

    fun printField(showShips: Boolean = true, debug: Boolean = false, player: Player) {
        println(" ===    ${player.name}    ===")
        val size = player.field().size
        if (debug) {
            print("      ")
            for (c in 0 until size) print("$c   ")
            println()
            fun printBorder() {
                print("   +")
                for (c in 0 until size) {
                    print("---+")
                }
                println()
            }
            for (r in 0 until size) {
                printBorder()
                print(" $r |")
                for (c in 0 until size) {
                    val cell = player.field()[r][c]
                    val displayCell = if (!showShips && cell == '#') '.' else cell
                    print(" $displayCell |")
                }
                println()
            }
            printBorder()
        }
        else{
            print("   ")
            for (c in 0 until player.field()[0].size) {
                print("$c ")
            }
            println()
            for (r in 0 until player.field().size) {
                print("$r  ")
                for (c in 0 until player.field()[r].size) {
                    val cell = player.field()[r][c]
                    if (!showShips && cell == '#') {
                        print(". ")
                    } else {
                        print("$cell ")
                    }
                }
                println()
            }
        }
    }
    fun isAlive(): Boolean {
        if (shipsLeft > 0) {
            return true
        }
        else {
            return false
        }
    }
    fun takeDamage(): Boolean {
        shipsLeft--
        if (isAlive()) {return true}
        else {return false}
    }