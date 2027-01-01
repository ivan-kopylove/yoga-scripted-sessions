package com.github.lazyf1sh.logic.phrase.builder.api;

import com.github.lazyf1sh.domain.SourceFile;

import java.util.List;

@FunctionalInterface
public interface SourceFileBuilderApi
{
    Result build();

    interface Result
    {

        <T> T adapt(ResultAdapter<T> resultAdapter);

        interface ResultAdapter<T>
        {

            T onSuccess(SuccessResult result);
        }

        record SuccessResult(List<SourceFile> sourceFiles) implements Result
        {

            @Override
            public <T> T adapt(ResultAdapter<T> resultAdapter)
            {
                return resultAdapter.onSuccess(this);
            }
        }
    }

    record Payload(String myPayload)
    {
    }
}
