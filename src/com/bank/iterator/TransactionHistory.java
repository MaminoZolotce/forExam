package com.bank.iterator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class TransactionHistory implements Iterable<String> {
    private List<String> records = new ArrayList<>();

    public void addRecord(String record) {
        records.add(record);
    }

    @Override
    public Iterator<String> iterator() {
        return records.iterator();
    }
}
