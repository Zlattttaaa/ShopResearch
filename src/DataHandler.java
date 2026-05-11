// Оброблення вхідних даних різного типу

public class DataHandler {

    // Узагальнений нестатичний метод
    public <T> String handleData(T[] items) {

        StringBuilder sb = new StringBuilder();

        int count = 0;

        // Цикл обробки масиву узагальненого типу
        for (T item : items) {

            count++;

            sb.append(
                    String.format("(%d) %s ", count, item)
            );
        }

        return sb.toString();
    }
}