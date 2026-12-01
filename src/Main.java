import essence.Book;

import java.util.List;
import java.util.Scanner;

class Main {
    static void main(String[] args) {
        Library library = new Library();

        library.bookAdd("После человека: Зоология будущего", "Дугал Диксон", 50002026, "9780312011635");
        library.bookAdd("Новые динозавры: Альтернативная эволюция", "Дугал Диксон", 2026, "9780881623017");
        library.bookAdd("Человек после человека: Антропология будущего", "Дугал Диксон", 5002026, "9780312035600");
        library.bookAdd("Дикий мир будущего", "Дугал Диксон, Джон Адамс", 200002026, "9781552977231");
        library.bookAdd("Все грядущие дни", "К. М. Кёсемен", 1000002026, "9781789652499");
        library.bookAdd("Все вчерашние: Уникальный взгляд на динозавров", "Джон Конвей, К. М. Кёсемен, Даррен Нейш", 66000000, "9781291177121");
        library.bookAdd("Все твои вчерашние", "К. М. Кёсемен", 66000000, "");
        library.bookAdd("Криптозоологикон: Том I", "Джон Конвей, К. М. Кёсемен, Даррен Нейш", 2026, "9781291621532");
        library.bookAdd("Экспедиция: Путешествие на Дарвин IV", "Уэйн Дуглас Барлоу", 2358, "9780894809828");
        library.bookAdd("Путеводитель Барлоу по внеземным существам", "Уэйн Барлоу", 2026, "9780894803246");
        library.bookAdd("Носатые: Форма и жизнь риноградов", "Харальд Штюмпке", 2026, "9780226778952");
        library.bookAdd("Будущая эволюция", "Питер Д. Уорд", 200002026, "9780716734963");
        library.bookAdd("Путеводитель зоолога по Галактике", "Арик Кершенбаум", 2026, "9781984881977");
        library.bookAdd("Животные: реальные и воображаемые", "Террил Уитлач", 2026, "9781933492926");
        library.bookAdd("Зелёный мир. Том 1", "Дугал Диксон", 2026, "9784478860588");
        library.bookAdd("Зелёный мир. Том 2", "Дугал Диксон", 2026, "9784478012512");

        Scanner sc = new Scanner(System.in);
        boolean isRunning = true;
        while(isRunning) {
            System.out.println("Библиотека спекулятивной биологии");
            System.out.println("управление \n [p]--- купить книгу\n [r]--- вернуть книгу\n [a]--- добавить книгу \n " +
                    "[v]--- посмотреть библитеку\n [e]--- выйти");
            String action = sc.nextLine();
            List<Book> books = library.getAllBooks();
            switch (action) {
                case "p":
                    System.out.println("хотите взять книгу напрокат");
                    System.out.println("для начала введите свою имя и фамилию");
                    System.out.print("имя:");
                    String firstName = sc.nextLine();
                    System.out.print("фамилия:");
                    String lastName = sc.nextLine();
                    int idReader = library.readerAdd(firstName, lastName);
                    System.out.println("теперь введите название желаемой книги");
                    System.out.print("название:");
                    String name = sc.nextLine();
                    if(library.loanAdd(name, idReader)){
                        System.out.println("книга успешно взята");
                    }else{
                        System.out.println("книгу не удалось взять");
                    }
                    break;
                case "r":
                    System.out.println("окно для возврашения книг");
                    System.out.println("введите название книги");
                    System.out.print("название:");
                    String name2 = sc.nextLine();
                    if(library.loanReturn(name2)){
                        System.out.println("книга успешно возврашена");
                    }else{
                        System.out.println("книгу не удалось вернуть");
                    }
                    break;
                case "a":
                    System.out.println("добавление новой книги");
                    System.out.println("заполните зачения");
                    System.out.print("название книги:");
                    String title = sc.nextLine();
                    System.out.print("имя автора:");
                    String author = sc.nextLine();
                    System.out.print("год выпуска:");
                    int year = sc.nextInt();
                    sc.nextLine();
                    System.out.print("введите Международный стандартный код книги:");
                    String isbn = sc.nextLine();
                    if(library.bookAdd(title, author, year, isbn)){
                        System.out.println("книга успешно добавлена");
                    }else{
                        System.out.println("книгу не удалось добавить");
                    }
                    break;
                case "v":
                    System.out.println("список всех книг библиотеки");
                    for (Book book : books) {
                        Book allBooks = book;
                        System.out.println(allBooks.toString());
                        System.out.println("   ");
                    }
                    break;
                case "e":
                    isRunning = false;
                    break;

            }
        }

    }
}
