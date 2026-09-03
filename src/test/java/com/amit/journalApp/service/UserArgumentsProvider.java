package com.amit.journalApp.service;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import com.amit.journalApp.entity.User;
import java.util.stream.Stream;
@Disabled
public class UserArgumentsProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext context) throws Exception {
        return Stream.of(
                Arguments.of(User.builder().username("Test1").password("Test1").build()),
                Arguments.of(User.builder().username("Test2").password("Test2").build())
        );
    }
}
