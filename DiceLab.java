public class DiceLab {
    public static void main(String[] args) {
        System.out.println(B1a());
        System.out.println(B1b());
        System.out.println(B1c());
    }
    public static double B1a() {
        double hi = 0;
        for (int i = 0; i <= 1000; i++) {
            Die d1 = new Die();
            Die d2 = new Die();
            if (d1.getValue() + d2.getValue() == 7) {
                hi++;
            }
        }
        return (hi / 1000);
    }

    public static int B1b() {
        Die[] die = new Die[5];
        for (int i = 0; i<=4; i++){
			die[i] = new Die(6);
		}
        int same = 0;
        int count = 0;
        while (same!=4){
			same = 0;
			for (int i = 0; i<=4; i++){
				die[i].roll();
			}
			for (int i = 0; i<4; i++){
				if (die[i].getValue()==die[i+1].getValue()){
					same++;
				}
			}
			count++;
		}
		return count;
				
    }

    public static String B1c() {
        int countd20 = 0;
        int count2d6 = 0;
        for (int i = 0; i <= 10000; i++) {
            Die d1 = new Die(20);
            if (d1.getValue() >= 15) {
                countd20++;
            }
        }
        for (int i = 0; i <= 10000; i++) {
            Die d2 = new Die();
            Die d3 = new Die();
            if (d2.getValue()+d3.getValue()>=9) {
                count2d6++;
            }
        }
        return ("d20: " + countd20 + " 2d6: " + count2d6);
    }
}
