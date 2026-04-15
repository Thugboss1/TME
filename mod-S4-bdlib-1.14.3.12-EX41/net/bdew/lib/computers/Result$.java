// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.computers;

import scala.concurrent.Future;
import scala.Predef$;
import scala.Tuple2;
import scala.collection.Seq;
import scala.collection.immutable.Map;
import scala.collection.immutable.List$;
import scala.Function1;
import scala.collection.immutable.List;

public final class Result$
{
    public static final Result$ MODULE$;
    
    static {
        new Result$();
    }
    
    public Result apply(final Result v) {
        return v;
    }
    
    public <T> Result.ResList apply(final List<T> v, final Function1<T, Result> f) {
        return new Result.ResList((List<Result>)v.map((Function1)f, List$.MODULE$.canBuildFrom()));
    }
    
    public <T> Result.ResMap apply(final Map<String, T> v, final Function1<T, Result> f) {
        return new Result.ResMap((Map<String, Result>)v.mapValues((Function1)f));
    }
    
    public Result List(final Seq<Result> vals) {
        return this.resList((List<Result>)vals.toList());
    }
    
    public Result Map(final Seq<Tuple2<String, Result>> vals) {
        return this.resMap((Map<String, Result>)vals.toMap(Predef$.MODULE$.$conforms()));
    }
    
    public Result resInt(final int v) {
        return new Result.ResInt(v);
    }
    
    public Result resFloat(final float v) {
        return new Result.ResFloat(v);
    }
    
    public Result resDouble(final double v) {
        return new Result.ResDouble(v);
    }
    
    public Result resBoolean(final boolean v) {
        return new Result.ResBoolean(v);
    }
    
    public Result resString(final String v) {
        return new Result.ResString(v);
    }
    
    public Result resMap(final Map<String, Result> v) {
        return new Result.ResMap(v);
    }
    
    public Result resList(final List<Result> v) {
        return new Result.ResList(v);
    }
    
    public Result resFuture(final Future<Result> v) {
        return new Result.ResFuture(v);
    }
    
    private Result$() {
        MODULE$ = this;
    }
}
