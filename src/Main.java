public class Main {
    public static void main(String[] args) {
        try {
            int[] numbers=new int[5];
            System.out.println(numbers[4]);//ArrayIndexOutOfBoundsException

            int result= 10/0;//ArithmeticException
        } catch(ArrayIndexOutOfBoundsException|ArithmeticException e){
            System.out.println("Ошибка: "+ e.getClass().getSimpleName());
        }

        System.out.println("Всё ок!");
    }
}