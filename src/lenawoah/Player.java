package lenawoah;

public class Player{
    public float hp;
    public float ce;
    public float dfns;
    public int x;
    public int y;
    public String character;

    public Player(String character, float hp, float ce, float dfns , int x, int y){
        this.hp = hp;
        this.ce = ce;
        this.dfns = dfns;
        this.x = x;
        this.y = y;
    }

    public static void meleeAttack(Enemy enemy, int dmg, float dfns){
        System.out.println("You attacked with a melee attack.");
        enemy.hp = Math.round(enemy.hp - dmg / dfns);
        // add blackflash
    }
    public static void block(Player player){
        System.out.println("You blocked.");
        player.dfns = player.dfns + 0.2f;
    }

}
