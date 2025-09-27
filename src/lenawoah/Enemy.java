package lenawoah;

public class Enemy{
    public float hp = 100;
    public float ce = 200;
    public float dfns = 1;
    public int x;
    public int y;
    public Enemy(float hp, float ce, float dfns,  int x, int y){
        this.hp = hp;
        this.ce = ce;
        this.dfns = dfns;
        this.x = x;
        this.y = y;
    }

    public static void meleeAttack(Player player, int dmg, float dfns){
        System.out.println("Enemy attacked with a melee attack.");
        player.hp = Math.round(player.hp - dmg / dfns);
    }

    public static void block(Enemy enemy){
        System.out.println("The enemy blocked.");
        enemy.dfns = 0.5F;
    }
}