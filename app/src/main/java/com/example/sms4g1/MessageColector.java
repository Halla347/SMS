package com.example.sms4g1;

import com.example.sms4g1.adapters.MessageAdapter;

import java.util.List;

import javax.sql.DataSource;

public class MessageColector {
    public static DataSource instance;

    private final List<Message> dataset;

    private MessageAdapter adapter;

    public MessageColector(List<Message> dataset) {
        this.dataset = dataset;
    }

}
