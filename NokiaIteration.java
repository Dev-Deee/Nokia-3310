import java.util.Scanner;
public class NokiaIteration{
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        boolean isRunning = true;

        while (isRunning) {

            System.out.println("""
                NOKIA MENU
                ---------------------------
                1. Phonebook
                2. Messages
                3. Chats
                4. Call register
                5. Tones
                6. Settings
                7. Call divert
                8. Games
                9. Calculator
                10. Reminder
                11. Clock
                12. Profiles
                13. SIM services
                14. Exit
                ----------------------------
                Enter a number to navigate:
                """);

            int phoneBook = input.nextInt();

            switch (phoneBook) {

                case 1 -> {
                    boolean phonebookRunning = true;

                    while (phonebookRunning){

                        System.out.println("""
                                PHONEBOOK
                                1. Search
                                2. Service Nos
                                3. Add name
                                4. Erase
                                5. Edit
                                6. Assign tone
                                7. Send business card
                                8. Options
                                9. Speed dials
                                10. Voice Tags
                                11. Back
                                """);

                        int option = input.nextInt();

                        switch (option) {

                            case 8 -> {
                                boolean optionsRunning = true;

                                while (optionsRunning) {
                                    System.out.println("""
                                            OPTIONS
                                            1. Type of view
                                            2. Memory Status
                                            4. Back
                                            """);

                                    int options = input.nextInt();

                                    if (options == 4) {
                                        optionsRunning = false;
                                    }
                                }
                            }

                            case 11 -> phonebookRunning = false;

                            default -> System.out.println("Feature not implemented.");
                        }
                    }
                }

                case 2 -> {
                    boolean messagesRunning = true;

                    while (messagesRunning) {
                        System.out.println("""
                                MESSAGES
                                1. Write message
                                2. Inbox
                                3. Outbox
                                4. Picture messages
                                5. Templates
                                6. Smileys
                                7. Message settings
                                11. Back
                                """);

                        int msg = input.nextInt();

                        switch (msg) {

                            case 7 -> {
                                boolean msgSetRunning = true;

                                while (msgSetRunning) {
                                    System.out.println("""
                                            MESSAGE SETTINGS
                                            1. Set
                                            2. Common
                                            3. Back
                                            """);

                                    int messageSetting = input.nextInt();

                                    switch (messageSetting) {
                                        case 1 -> System.out.println("""
                                                1. Message centre number
                                                2. Message sent as
                                                3. Message validity
                                                """);

                                        case 2 -> System.out.println("""
                                                1. Delivery Reports
                                                2. Reply via same Centre
                                                3. Character Support
                                                """);

                                        case 3 -> msgSetRunning = false;
                                    }
                                }
                            }

                            case 11 -> messagesRunning = false;
                            default -> System.out.println("Feature not implemented.");
                        }
                    }
                }

                case 3 -> {
                    System.out.println("1. Chat\n");
                }

                case 4 -> {
                    boolean callRegRunning = true;

                    while (callRegRunning) {
                        System.out.println("""
                                CALL REGISTER
                                1. Missed calls
                                2. Received calls
                                3. Dialled numbers
                                4. Erase recent call lists
                                5. Show call duration
                                6. Show call cost
                                7. Call cost settings
                                8. Prepaid credit
                                11. Back
                                """);

                        int callReg = input.nextInt();

                        switch (callReg) {
                            case 11 -> callRegRunning = false;
                            default -> System.out.println("Feature not implemented.");
                        }
                    }
                }

                case 5 -> {
                    boolean tonesRunning = true;

                    while (tonesRunning) {
                        System.out.println("""
                                TONES
                                1. Ringing tones
                                2. Ringing volumes
                                3. Incoming call alert
                                4. Composer
                                5. Message alert tones
                                6. Keypad tones
                                7. Warning and game tones
                                8. Vibrating alert
                                9. Screen saver
                                11. Back
                                """);

                        int tones = input.nextInt();
                        if (tones == 11) tonesRunning = false;
                    }
                }

                case 6 -> {
                    boolean settingsRunning = true;

                    while (settingsRunning) {
                        System.out.println("""
                                SETTINGS
                                1. Call settings
                                2. Phone settings
                                3. Security settings
                                4. Restore factory settings
                                11. Back
                                """);

                        int settings = input.nextInt();
                        if (settings == 11) settingsRunning = false;
                    }
                }

                case 7 -> System.out.println("1. Call divert\n");
                case 8 -> System.out.println("1. Games\n");
                case 9 -> System.out.println("1. Calculator\n");
                case 10 -> System.out.println("1. Reminder\n");
                case 11 -> System.out.println("""
                        1. Alarm clock
                        2. Clock settings
                        3. Date setting
                        4. Stopwatch
                        5. Countdown timer
                        6. Auto update of date and time
                        """);

                case 12 -> System.out.println("1. Profiles\n");
                case 13 -> System.out.println("1. SIM services\n");

                case 14 -> {
                    isRunning = false;
                    System.out.println("Exiting Nokia Menu...");
                }

                default -> System.out.println("Invalid option.");
            }
        }
    }
}

