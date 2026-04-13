import java.util.Scanner;

public class Main {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    static class SinglyLinkedList {
        private Node head;

        // 1. Добавить элемент в начало
        public void addFirst(int value) {
            Node newNode = new Node(value);
            newNode.next = head;
            head = newNode;
        }

        // 2. Добавить элемент в конец
        public void addLast(int value) {
            Node newNode = new Node(value);

            if (head == null) {
                head = newNode;
                return;
            }

            Node current = head;
            while (current.next != null) {
                current = current.next;
            }

            current.next = newNode;
        }

        // 3. Удалить последний элемент
        public void removeLast() {
            if (head == null) {
                System.out.println("Список пуст.");
                return;
            }

            if (head.next == null) {
                head = null;
                return;
            }

            Node current = head;
            while (current.next.next != null) {
                current = current.next;
            }

            current.next = null;
        }

        // 4. Вывести все элементы
        public void printList() {
            if (head == null) {
                System.out.println("Список пуст.");
                return;
            }

            Node current = head;
            while (current != null) {
                System.out.print(current.data + " ");
                current = current.next;
            }
            System.out.println();
        }

        // 5. Поиск элемента
        public boolean search(int value) {
            Node current = head;

            while (current != null) {
                if (current.data == value) {
                    return true;
                }
                current = current.next;
            }

            return false;
        }

        // 6. Вставить элемент на заданную позицию
        // Позиция начинается с 0
        public void insertAt(int index, int value) {
            if (index < 0) {
                System.out.println("Некорректный индекс.");
                return;
            }

            if (index == 0) {
                addFirst(value);
                return;
            }

            Node newNode = new Node(value);
            Node current = head;
            int currentIndex = 0;

            while (current != null && currentIndex < index - 1) {
                current = current.next;
                currentIndex++;
            }

            if (current == null) {
                System.out.println("Индекс выходит за границы списка.");
                return;
            }

            newNode.next = current.next;
            current.next = newNode;
        }

        // 7. Удалить элемент по значению
        public void removeByValue(int value) {
            if (head == null) {
                System.out.println("Список пуст.");
                return;
            }

            if (head.data == value) {
                head = head.next;
                return;
            }

            Node current = head;
            while (current.next != null && current.next.data != value) {
                current = current.next;
            }

            if (current.next == null) {
                System.out.println("Элемент не найден.");
                return;
            }

            current.next = current.next.next;
        }

        // 8. Объединить два списка в один
        public void merge(SinglyLinkedList other) {
            if (other == null || other.head == null) {
                return;
            }

            if (this.head == null) {
                this.head = other.head;
                return;
            }

            Node current = this.head;
            while (current.next != null) {
                current = current.next;
            }

            current.next = other.head;
        }

        // 9. Развернуть список
        public void reverse() {
            Node prev = null;
            Node current = head;
            Node next = null;

            while (current != null) {
                next = current.next;   // сохраняем следующий узел
                current.next = prev;   // разворачиваем ссылку
                prev = current;        // сдвигаем prev
                current = next;        // переходим дальше
            }

            head = prev;
        }

        // 10. Сортировка списка (вставками)
        public void insertionSort() {
            Node sorted = null;
            Node current = head;

            while (current != null) {
                Node next = current.next;
                sorted = sortedInsert(sorted, current);
                current = next;
            }

            head = sorted;
        }

        // Вспомогательный метод для insertion sort
        private Node sortedInsert(Node sortedHead, Node newNode) {
            if (sortedHead == null || newNode.data <= sortedHead.data) {
                newNode.next = sortedHead;
                return newNode;
            }

            Node current = sortedHead;
            while (current.next != null && current.next.data < newNode.data) {
                current = current.next;
            }

            newNode.next = current.next;
            current.next = newNode;

            return sortedHead;
        }
    }

    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();

        // 1. Добавление в начало
        list.addFirst(3);
        list.addFirst(2);
        list.addFirst(1);

        // 2. Добавление в конец
        list.addLast(4);
        list.addLast(5);

        System.out.println("Список после addFirst и addLast:");
        list.printList(); // 1 2 3 4 5

        // 3. Удаление последнего элемента
        list.removeLast();
        System.out.println("После removeLast:");
        list.printList(); // 1 2 3 4

        // 4. Печать уже показана выше

        // 5. Поиск элемента
        System.out.println("Поиск 3: " + list.search(3)); // true
        System.out.println("Поиск 10: " + list.search(10)); // false

        // 6. Вставка по индексу
        list.insertAt(2, 99);
        System.out.println("После insertAt(2, 99):");
        list.printList(); // 1 2 99 3 4

        // 7. Удаление по значению
        list.removeByValue(99);
        System.out.println("После removeByValue(99):");
        list.printList(); // 1 2 3 4

        // 8. Объединение двух списков
        SinglyLinkedList list2 = new SinglyLinkedList();
        list2.addLast(7);
        list2.addLast(8);
        list2.addLast(9);

        list.merge(list2);
        System.out.println("После merge:");
        list.printList(); // 1 2 3 4 7 8 9

        // 9. Разворот списка
        list.reverse();
        System.out.println("После reverse:");
        list.printList(); // 9 8 7 4 3 2 1

        // 10. Сортировка
        list.insertionSort();
        System.out.println("После insertionSort:");
        list.printList(); // 1 2 3 4 7 8 9
    }
}
