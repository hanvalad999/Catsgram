package ru.yandex.practicum.catsgram.model;

import lombok.EqualsAndHashCode;

@EqualsAndHashCode(of = {"idImage"})
public class Image {
    private Long idImage;
    private long postId;
    private String originalFileName;
    private String filePath;
}
