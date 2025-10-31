public Integer findMiddle(List<Integer> list) {
    Integer size = list.size()
    if (size == 1) return 0

    return (size / 2)
}

public List<Integer> mergeSort(List<Integer> array) {
    println(array)

    Integer middle = findMiddle(array)
    if (middle == 0) {
        return array
    }

    List<Integer> subList = array.subList(0, middle)
    List<Integer> nextSubList = array.subList(middle, array.size())

    List<Integer> newSubList = mergeSort(subList)
    List<Integer> newNextSubList = mergeSort(nextSubList)

    List<Integer> arrangedList = arrangeList(newSubList, newNextSubList)

    return arrangedList
}

public List<Integer> arrangeList(List<Integer> list, List<Integer> nextList) {
    List<Integer> newList = new ArrayList<>();
    int i = 0, j = 0;

    while (i < list.size() && j < nextList.size()) {
        if (list.get(i) <= nextList.get(j)) {
            newList.add(list.get(i));
            i++;
        } else {
            newList.add(nextList.get(j));
            j++;
        }
    }

    newList.addAll(list.subList(i, list.size()));
    newList.addAll(nextList.subList(j, nextList.size()));

    return newList;
}

List<Integer> mainArray = [3, 8, 5, 7, 2, 6, 4, 1]
println(mergeSort(mainArray))

