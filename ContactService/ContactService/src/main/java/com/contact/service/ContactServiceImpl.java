package com.contact.service;

import com.contact.ContactServiceApplication;
import com.contact.model.Contact;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ContactServiceImpl implements ContactService{

List<Contact> list = List.of(
        new Contact(101l,"virat@gmail.com","Virat",1001l),
        new Contact(102l,"viru@gmail.com","Sehwag",1001l),
        new Contact(103l,"yuvi@gmail.com","Yuvraj",1002l),
        new Contact(104l,"sachin@gmail.com","Sachin",1003l),
        new Contact(105l,"dravid@gmail.com","Dravid",1003l)
);

    @Override
    public List<Contact> getContactsOfUser(Long userid) {
        return list.stream().filter(contact -> contact.getUserId().equals(userid)).collect(Collectors.toList());
    }
}
