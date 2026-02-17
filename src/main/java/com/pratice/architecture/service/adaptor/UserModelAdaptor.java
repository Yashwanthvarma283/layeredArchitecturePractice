package com.pratice.architecture.service.adaptor;


import lombok.Builder;

@Builder
public record UserModelAdaptor(
        ContactsAdaptor contactsAdaptor,
        PersonalAdaptor personalAdaptor
) {
}
