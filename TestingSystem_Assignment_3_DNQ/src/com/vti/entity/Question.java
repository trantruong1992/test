package com.vti.entity;

import java.time.LocalDateTime;

public class Question {
    public int id;
    public String content;
    public TypeQuestion type;
    public Account creator;
    public LocalDateTime createDate;
}
