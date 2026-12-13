package com.pluralsight.demo.internship.exception;

// thrown when a company tries to post the same internship twice
public class DuplicateInternshipException extends RuntimeException {

    public DuplicateInternshipException(String title, String company) {
        super(company + " already has an internship called " + title);
    }
}
