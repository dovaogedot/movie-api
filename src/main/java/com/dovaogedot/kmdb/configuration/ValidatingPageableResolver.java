package com.dovaogedot.kmdb.configuration;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableHandlerMethodArgumentResolver;
import org.springframework.data.web.SortHandlerMethodArgumentResolver;
import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;
import org.springframework.web.method.support.ModelAndViewContainer;

import com.dovaogedot.kmdb.exception.PaginationException;

import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.bind.support.WebDataBinderFactory;

@Configuration
public class ValidatingPageableResolver extends PageableHandlerMethodArgumentResolver {

    final int MAX_PAGE_SIZE = 100;
    final int MIN_PAGE_SIZE = 1;

    public ValidatingPageableResolver(SortHandlerMethodArgumentResolver sortResolver) {
        super(sortResolver);
    }

    @Override
    public @NonNull Pageable resolveArgument(
            @NonNull org.springframework.core.MethodParameter methodParameter,
            @Nullable ModelAndViewContainer mavContainer,
            @NonNull NativeWebRequest webRequest,
            @Nullable WebDataBinderFactory binderFactory) {

        var rawPage = webRequest.getParameter(getPageParameterName());
        var rawSize = webRequest.getParameter(getSizeParameterName());

        if (rawPage != null) {
            try {
                int p = Integer.parseInt(rawPage);
                if (p < 0) {
                    throw new PaginationException("Page number must not be negative");
                }
            } catch (NumberFormatException ex) {
                throw new PaginationException("Page number must be an integer");
            }
        }

        if (rawSize != null) {
            try {
                int s = Integer.parseInt(rawSize);
                if (s < MIN_PAGE_SIZE || s > MAX_PAGE_SIZE) {
                    throw new PaginationException("Page size must be between " + MIN_PAGE_SIZE + " and " + MAX_PAGE_SIZE);
                }
            } catch (NumberFormatException ex) {
                throw new PaginationException("Page size must be an integer");
            }
        }

        return super.resolveArgument(methodParameter, mavContainer, webRequest, binderFactory);
    }

}
