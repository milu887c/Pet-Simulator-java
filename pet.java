import java.util.Scanner;



public class pet {
    static void addTo(String [] x, int [] y, String t, int d) {
        for (int i = 0; i < x.length; i++) {
            if (x[i].equals(t)) {
                y[i] += d;
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("=== WELCOME TO PET SIMULATOR ===");

        System.out.println("\nSKILLS LIST:\n1) happiness\n2) dextery" +
            "\n3) Hunger\n4) Social\n5) Energy\n6) Fun\n7) Charisma" +
            "\n"
        );
        
// ========= LISTA ============        
        String[] skill = {
            "happines", "dextery", "Hunger", "Social", "Energy", "Fun", "Charisma"
        };


// ========= DEFINE VARIABLES ==========

        String name;
        int f;
        int se;
        int t;

// =========== INPUTS ========
 
       
        Scanner s = new Scanner(System.in);

        // ===== FIRST ==========
        System.out.print("Chose the first skill: ");
        f = s.nextInt();
        while (f <= 0 || f > 7) {
            System.out.print("Invalid Value (must be 1-7)\nChose the first skill: ");
            f = s.nextInt();
        }
        
        // ===== SECOND ==========
        System.out.print("Chose the second skill: ");
        se = s.nextInt();
        while (true) {
            if (se <= 0 || se > 7 ) {
            System.out.print("\nInvalid Value (must be 1-7)\nChose the second skill: ");
            se = s.nextInt();
            continue;
            } if (se == f) {
            System.out.print("\nChose a diferent skill!\nChose the second skill: ");
            se = s.nextInt();
            continue;
            } break;
        }
    
        // ===== THIRD ==========
        System.out.print("Chose the third skill: ");
        t = s.nextInt();
        while (true) {
            if (t <= 0 || t > 7 ) {
            System.out.print("\nInvalid Value (must be 1-7)\nChose the third skill: ");
            t = s.nextInt();
            continue;
            } if (t == f || t == se) {
            System.out.print("\nChose a diferent skill!\nChose the third skill: ");
            t = s.nextInt();
            continue;
            } break;
        } 
        

        // ========= NAME =============

        s.nextLine();

        System.out.print("\nGive your pet a name: ");
        name = s.nextLine();


// ======== DESICIONES ==========

       String[] sk = {skill[f-1], skill[se-1], skill[t-1] };
       int[] de = {10, 10, 10};


// ============ PANTALLA ==============
        while (true) {
            System.out.print("\nName of Sim: " + name + "\r\n" + //
                            "\r\n" + //
                            " |\\__/,|   (`\\\r\n" + //
                            " |o o  |__ _)\r\n" + //
                            " _.( T   )  `  /\r\n" + //
                            "((_ `^--' /_<  \\\r\n" + //
                            "`` `-'(((/  (((/\r\n" + //
                            "\r\n" + //
                            sk[0] + ": " + de[0] +"\r\n" + //
                            sk[1] + ": " + de[1] +"\r\n" + //
                            sk[2] + ": " + de[2] +"\r\n" + //
                            "\r\n" );
                            
                            String action = "";
                            while (true) {
                                System.out.print("Enter [p] for PLAY, [e] for EAT, [s] for SLEEP or [x] to QUIT\nWhat's your next action?: ");
                                action = s.nextLine().trim().toLowerCase();
                                if (action.equals("p") || action.equals("e") || 
                                action.equals("s") || action.equals("x")) {
                                    break;
                                }
                                System.out.println("\nInvalid action. Please enter p, e, s or x.\n");
                            } 

                        
                                if (action.equals("p")) {
                                    addTo (sk ,de, "happines", +2);
                                    addTo(sk, de, "dextery", +2);
                                    addTo(sk, de, "Hunger", -3);
                                    addTo(sk, de, "Social", +1);
                                    addTo(sk, de, "Energy", -2);
                                    addTo(sk, de, "Fun", +3);
                                    addTo(sk, de, "Charisma", +2);
                                }

                                else if (action.equals("e")) {
                                    addTo (sk ,de, "happines", +2);
                                    addTo(sk, de, "dextery", +0);
                                    addTo(sk, de, "Hunger", +5);
                                    addTo(sk, de, "Social", +1);
                                    addTo(sk, de, "Energy", -2);
                                    addTo(sk, de, "Fun", +3);
                                    addTo(sk, de, "Charisma", +2);
                            
                                }
                        
                                else if (action.equals("s")) {
                                    addTo (sk ,de, "happines", +1);
                                    addTo(sk, de, "dextery", +0);
                                    addTo(sk, de, "Hunger", -1);
                                    addTo(sk, de, "Social", +0);
                                    addTo(sk, de, "Energy", +7);
                                    addTo(sk, de, "Fun", +1);
                                    addTo(sk, de, "Charisma", +2);
                                }

                                else if (action.equals("x")) {
                                    System.out.println("\n===== THANKS FOR PLAYING! =====");
                                    break;
                                }

                                } 
                                s.close();              
    }
}
