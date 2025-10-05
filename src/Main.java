import java.util.Arrays;

public class Main {
    public static void main(String[] args){

        // Задание 1
        /*
        a1 будет ссылаться на тот же массив, что и a2
        Исходный массив a1 становится недоступ и будет удалён
        сбощиком мусора, если на него нет других ссылок
        */

        // Задание 2
        int[] arr = {1, 2, 3, 4};
        System.out.println("toString: " + Arrays.toString(arr));
        // Вывод: toString: [1, 2, 3, 4]

        int[] arr1 = {2, 1, 3, 4};
        // Сортирует в порядке возрастания
        Arrays.sort(arr1);
        System.out.println("sorted: " + Arrays.toString(arr1));
        // Бинарный поиск элемента (только в отсортированном массиве) 
        int index = Arrays.binarySearch(arr, 1);
        System.out.println("binarySearch 1: " + index);
        // Вывод: binarySearch 1: 0

        // Сравнивает по элементам
        boolean eq = Arrays.equals(arr, arr1);
        System.out.println("equals: " + eq);
        // Вывод: equals: true (так как arr1 был отсортирован)

        char[] arr2 = {'a', 'b', 'c', 'd'};
        char[] arr3 = {'b', 'b', 'c', 'd'};
        // Сравниваем лексиграфически
        // Если равны то 0, >0 - первый больше, <0 - первый меньше
        int cmp = Arrays.compare(arr2, arr3);
        System.out.println("compare: " + cmp);


    }
}