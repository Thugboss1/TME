// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.helpers;

import java.util.Map;
import com.rwtema.extrautils2.utils.LogHelper;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.stream.Stream;
import java.util.ArrayList;
import com.google.common.collect.Lists;
import java.util.List;
import java.util.HashMap;

public class TraceHelper
{
    final String name;
    public HashMap<List<StackTraceElement>, Integer> elements;
    int n;
    
    public TraceHelper(final String name) {
        this.elements = new HashMap<List<StackTraceElement>, Integer>();
        this.n = 0;
        this.name = name;
    }
    
    public void log() {
        final RuntimeException runtimeException = new RuntimeException();
        this.log(runtimeException);
    }
    
    public void log(final Throwable err) {
        this.log(err.getStackTrace());
    }
    
    public void log(final StackTraceElement[] stackTrace) {
        final ArrayList<StackTraceElement> stackTraceElements = Lists.newArrayList((Object[])stackTrace);
        this.elements.merge(stackTraceElements, 1, (integer, integer2) -> integer + integer2);
        ++this.n;
        if (this.n % 1024 == 0) {
            this.report();
        }
    }
    
    public void report() {
        LogHelper.info("\n" + this.name + "\n\n" + this.elements.entrySet().stream().flatMap(e -> Stream.concat((Stream<?>)Stream.of((T[])new String[] { "\n", e.getValue().toString(), "" }), e.getKey().stream().map((Function<? super Object, ?>)Object::toString))).collect((Collector<? super Object, ?, String>)Collectors.joining("\n")), new Object[0]);
    }
}
