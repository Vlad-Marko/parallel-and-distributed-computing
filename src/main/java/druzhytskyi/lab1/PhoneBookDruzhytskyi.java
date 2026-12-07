package druzhytskyi.lab1;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class PhoneBookDruzhytskyi {

    public PhoneBookDruzhytskyi(){
    }

    Map<String, String> phonebook = new HashMap<>();

    public Map<String, String> getPhonebook() {
        return phonebook;
    }

    Scanner scanner = new Scanner(System.in);


    public void start(){

        boolean v = true;
        while (v) {
            menu();
            switch (scanner.nextLine()) {
                case "1" -> {
                    searchContact();
                }
                case "2" -> {
                    allContacts();
                }
                case "3" -> {
                    addContact();
                }
                case "4" -> {
                    deleteContact();
                }
                case "5" -> {
                    v = false;
                    System.out.println("Дякуємо. До побачення.");
                }
                default -> {
                    System.out.println("Оберіть валідний варіант");
                }
            }
        }

    }

    public void setPhonebook(Map<String, String> phonebook) {
        this.phonebook = phonebook;
    }


    public void addContact(){
        System.out.println("Введіть ім'я номеру: ");


        String name = scanner.nextLine().trim();

        System.out.println(name);
        if(name.isEmpty()){
            System.out.println("Ім'я не може бути пустим");
        } else if (phonebook.containsKey(name)) {
            System.out.println("Ім'я існує. Номер буде перезаписано.");
            System.out.println("Введіть номер: ");
            String number = scanner.nextLine();
            phonebook.replace(name, number);


        }else {
            System.out.println("Введіть номер: ");
            String number = scanner.nextLine();
            System.out.println(number);
            phonebook.put(name, number);
        }

    }
    public String searchContact(){
        System.out.println("Введіть назву номеру для дії: ");
        String name = scanner.nextLine();
        if(phonebook.containsKey(name)){
            phonebook.get(name);
            System.out.println("Контакт з назвою " + name + " знайдено. Номер: " + phonebook.get(name));
            return name;
        }else {
            System.out.println("Контакт з назвою " + name + " не знайдено.");
            return null;
        }

//        for (Map.Entry <String, String> e : phonebook.entrySet() ){
//            if(e.getKey().equals(name) ){
//                System.out.println("Контакт з назвою " + name + " знайдено. Номер: " + e.getValue());
//                return name;
//            }
//        }
//        System.out.println("Контакт з назвою " + name + " не знайдено.");
//        return null;
    }

    public void deleteContact(){
        String value = searchContact();
        if(value != null){
            phonebook.remove(value);
            System.out.println("Контакт видалено.");
        }

    }
    public void allContacts(){
        if(phonebook.isEmpty()){
            System.out.println("Телефонна книга порожня.");
        }else {
            for (Map.Entry <String, String> e : phonebook.entrySet() ) {
                System.out.println("Номер телефону " + e.getKey() + " : " + e.getValue());
        }
        }
    }


//    public boolean isExist(String value){
//            if(phonebook.containsKey(value)){
//                return true;
//            };
//        return false;
//
//    }

    public void menu(){
        System.out.println("Телефонна книга: ");
        System.out.println("Оберіть наступну дію. Введіть номер дії: ");
        System.out.println("1: Знайти номер.");
        System.out.println("2: Переглянути список номерів.");
        System.out.println("3: Додати номер.");
        System.out.println("4: Видалити номер.");
        System.out.println("5: Вийти.");
    }


    public static void main(String[] args) {

        PhoneBookDruzhytskyi phoneBook = new PhoneBookDruzhytskyi();
//        phoneBook.getPhonebook().put("Влад", "123");
//        phoneBook.getPhonebook().put("Анна", "123");
//        phoneBook.getPhonebook().put("Марко", "123");

                phoneBook.start();




    }
}

