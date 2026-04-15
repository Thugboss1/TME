// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectObjectObjectObjectToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectObjectObjectToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectObjectToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectObjectBooleanToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectBooleanToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncBooleanBooleanBooleanBooleanToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncBooleanBooleanBooleanToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncBooleanBooleanToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncBooleanToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectObjectDoubleToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectDoubleToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncDoubleDoubleDoubleDoubleToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncDoubleDoubleDoubleToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncDoubleDoubleToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncDoubleToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectObjectLongToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectLongToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncLongLongLongLongToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncLongLongLongToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncLongLongToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncLongToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectBooleanObjectToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectObjectObjectObjectToBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectObjectObjectToBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectObjectToBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectToBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectBooleanBooleanToBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectBooleanBooleanToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectBooleanToBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncBooleanBooleanBooleanBooleanToBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncBooleanBooleanBooleanToBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncBooleanBooleanToBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncBooleanToBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectDoubleDoubleToBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectBooleanDoubleToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectDoubleToBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncDoubleDoubleDoubleDoubleToBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncDoubleDoubleDoubleToBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncDoubleDoubleToBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncDoubleToBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectLongLongToBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectBooleanLongToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectLongToBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncLongLongLongLongToBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncLongLongLongToBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncLongLongToBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncLongToBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectDoubleObjectToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectObjectObjectObjectToDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectObjectObjectToDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectObjectToDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectToDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectBooleanBooleanToDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectDoubleBooleanToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectBooleanToDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncBooleanBooleanBooleanBooleanToDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncBooleanBooleanBooleanToDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncBooleanBooleanToDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncBooleanToDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectDoubleDoubleToDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectDoubleDoubleToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectDoubleToDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncDoubleDoubleDoubleDoubleToDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncDoubleDoubleDoubleToDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncDoubleDoubleToDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncDoubleToDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectLongLongToDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectDoubleLongToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectLongToDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncLongLongLongLongToDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncLongLongLongToDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncLongLongToDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncLongToDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectLongObjectToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectObjectObjectObjectToLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectObjectObjectToLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectObjectToLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectToLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectBooleanBooleanToLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectLongBooleanToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectBooleanToLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncBooleanBooleanBooleanBooleanToLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncBooleanBooleanBooleanToLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncBooleanBooleanToLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncBooleanToLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectDoubleDoubleToLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectLongDoubleToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectDoubleToLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncDoubleDoubleDoubleDoubleToLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncDoubleDoubleDoubleToLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncDoubleDoubleToLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncDoubleToLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectLongLongToLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectLongLongToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectLongToLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.StringFunctionPenta;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncLongLongLongLongToLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.StringFunctionQuad;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncLongLongLongToLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.StringFunctionTri;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncLongLongToLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.StringFunctionBi;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncLongToLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeFunc;

public abstract class FunctionContextBase
{
    protected abstract <F extends INodeFunc> F putFunction(final String p0, final F p1);
    
    public NodeFuncLongToLong put_l_l(final String name, final NodeFuncLongToLong.IFuncLongToLong func) {
        return this.putFunction(name, new NodeFuncLongToLong(name, func));
    }
    
    public NodeFuncLongToLong put_l_l(final String name, final NodeFuncLongToLong.IFuncLongToLong func, final StringFunctionBi stringFunction) {
        return this.putFunction(name, new NodeFuncLongToLong(func, stringFunction));
    }
    
    public NodeFuncLongLongToLong put_ll_l(final String name, final NodeFuncLongLongToLong.IFuncLongLongToLong func) {
        return this.putFunction(name, new NodeFuncLongLongToLong(name, func));
    }
    
    public NodeFuncLongLongToLong put_ll_l(final String name, final NodeFuncLongLongToLong.IFuncLongLongToLong func, final StringFunctionTri stringFunction) {
        return this.putFunction(name, new NodeFuncLongLongToLong(func, stringFunction));
    }
    
    public NodeFuncLongLongLongToLong put_lll_l(final String name, final NodeFuncLongLongLongToLong.IFuncLongLongLongToLong func) {
        return this.putFunction(name, new NodeFuncLongLongLongToLong(name, func));
    }
    
    public NodeFuncLongLongLongToLong put_lll_l(final String name, final NodeFuncLongLongLongToLong.IFuncLongLongLongToLong func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncLongLongLongToLong(func, stringFunction));
    }
    
    public NodeFuncLongLongLongLongToLong put_llll_l(final String name, final NodeFuncLongLongLongLongToLong.IFuncLongLongLongLongToLong func) {
        return this.putFunction(name, new NodeFuncLongLongLongLongToLong(name, func));
    }
    
    public NodeFuncLongLongLongLongToLong put_llll_l(final String name, final NodeFuncLongLongLongLongToLong.IFuncLongLongLongLongToLong func, final StringFunctionPenta stringFunction) {
        return this.putFunction(name, new NodeFuncLongLongLongLongToLong(func, stringFunction));
    }
    
    public <A> NodeFuncObjectLongToLong<A> put_ol_l(final String name, final Class<A> argTypeA, final NodeFuncObjectLongToLong.IFuncObjectLongToLong<A> func) {
        return this.putFunction(name, new NodeFuncObjectLongToLong<A>(name, argTypeA, func));
    }
    
    public <A> NodeFuncObjectLongToLong<A> put_ol_l(final String name, final Class<A> argTypeA, final NodeFuncObjectLongToLong.IFuncObjectLongToLong<A> func, final StringFunctionTri stringFunction) {
        return this.putFunction(name, new NodeFuncObjectLongToLong<A>(argTypeA, func, stringFunction));
    }
    
    public <A, R> NodeFuncObjectLongLongToObject<A, R> put_oll_o(final String name, final Class<A> argTypeA, final Class<R> returnType, final NodeFuncObjectLongLongToObject.IFuncObjectLongLongToObject<A, R> func) {
        return this.putFunction(name, new NodeFuncObjectLongLongToObject<A, R>(name, argTypeA, returnType, func));
    }
    
    public <A, R> NodeFuncObjectLongLongToObject<A, R> put_oll_o(final String name, final Class<A> argTypeA, final Class<R> returnType, final NodeFuncObjectLongLongToObject.IFuncObjectLongLongToObject<A, R> func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncObjectLongLongToObject<A, R>(argTypeA, returnType, func, stringFunction));
    }
    
    public <A> NodeFuncObjectLongLongToLong<A> put_oll_l(final String name, final Class<A> argTypeA, final NodeFuncObjectLongLongToLong.IFuncObjectLongLongToLong<A> func) {
        return this.putFunction(name, new NodeFuncObjectLongLongToLong<A>(name, argTypeA, func));
    }
    
    public <A> NodeFuncObjectLongLongToLong<A> put_oll_l(final String name, final Class<A> argTypeA, final NodeFuncObjectLongLongToLong.IFuncObjectLongLongToLong<A> func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncObjectLongLongToLong<A>(argTypeA, func, stringFunction));
    }
    
    public NodeFuncDoubleToLong put_d_l(final String name, final NodeFuncDoubleToLong.IFuncDoubleToLong func) {
        return this.putFunction(name, new NodeFuncDoubleToLong(name, func));
    }
    
    public NodeFuncDoubleToLong put_d_l(final String name, final NodeFuncDoubleToLong.IFuncDoubleToLong func, final StringFunctionBi stringFunction) {
        return this.putFunction(name, new NodeFuncDoubleToLong(func, stringFunction));
    }
    
    public NodeFuncDoubleDoubleToLong put_dd_l(final String name, final NodeFuncDoubleDoubleToLong.IFuncDoubleDoubleToLong func) {
        return this.putFunction(name, new NodeFuncDoubleDoubleToLong(name, func));
    }
    
    public NodeFuncDoubleDoubleToLong put_dd_l(final String name, final NodeFuncDoubleDoubleToLong.IFuncDoubleDoubleToLong func, final StringFunctionTri stringFunction) {
        return this.putFunction(name, new NodeFuncDoubleDoubleToLong(func, stringFunction));
    }
    
    public NodeFuncDoubleDoubleDoubleToLong put_ddd_l(final String name, final NodeFuncDoubleDoubleDoubleToLong.IFuncDoubleDoubleDoubleToLong func) {
        return this.putFunction(name, new NodeFuncDoubleDoubleDoubleToLong(name, func));
    }
    
    public NodeFuncDoubleDoubleDoubleToLong put_ddd_l(final String name, final NodeFuncDoubleDoubleDoubleToLong.IFuncDoubleDoubleDoubleToLong func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncDoubleDoubleDoubleToLong(func, stringFunction));
    }
    
    public NodeFuncDoubleDoubleDoubleDoubleToLong put_dddd_l(final String name, final NodeFuncDoubleDoubleDoubleDoubleToLong.IFuncDoubleDoubleDoubleDoubleToLong func) {
        return this.putFunction(name, new NodeFuncDoubleDoubleDoubleDoubleToLong(name, func));
    }
    
    public NodeFuncDoubleDoubleDoubleDoubleToLong put_dddd_l(final String name, final NodeFuncDoubleDoubleDoubleDoubleToLong.IFuncDoubleDoubleDoubleDoubleToLong func, final StringFunctionPenta stringFunction) {
        return this.putFunction(name, new NodeFuncDoubleDoubleDoubleDoubleToLong(func, stringFunction));
    }
    
    public <A> NodeFuncObjectDoubleToLong<A> put_od_l(final String name, final Class<A> argTypeA, final NodeFuncObjectDoubleToLong.IFuncObjectDoubleToLong<A> func) {
        return this.putFunction(name, new NodeFuncObjectDoubleToLong<A>(name, argTypeA, func));
    }
    
    public <A> NodeFuncObjectDoubleToLong<A> put_od_l(final String name, final Class<A> argTypeA, final NodeFuncObjectDoubleToLong.IFuncObjectDoubleToLong<A> func, final StringFunctionTri stringFunction) {
        return this.putFunction(name, new NodeFuncObjectDoubleToLong<A>(argTypeA, func, stringFunction));
    }
    
    public <A, R> NodeFuncObjectLongDoubleToObject<A, R> put_old_o(final String name, final Class<A> argTypeA, final Class<R> returnType, final NodeFuncObjectLongDoubleToObject.IFuncObjectLongDoubleToObject<A, R> func) {
        return this.putFunction(name, new NodeFuncObjectLongDoubleToObject<A, R>(name, argTypeA, returnType, func));
    }
    
    public <A, R> NodeFuncObjectLongDoubleToObject<A, R> put_old_o(final String name, final Class<A> argTypeA, final Class<R> returnType, final NodeFuncObjectLongDoubleToObject.IFuncObjectLongDoubleToObject<A, R> func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncObjectLongDoubleToObject<A, R>(argTypeA, returnType, func, stringFunction));
    }
    
    public <A> NodeFuncObjectDoubleDoubleToLong<A> put_odd_l(final String name, final Class<A> argTypeA, final NodeFuncObjectDoubleDoubleToLong.IFuncObjectDoubleDoubleToLong<A> func) {
        return this.putFunction(name, new NodeFuncObjectDoubleDoubleToLong<A>(name, argTypeA, func));
    }
    
    public <A> NodeFuncObjectDoubleDoubleToLong<A> put_odd_l(final String name, final Class<A> argTypeA, final NodeFuncObjectDoubleDoubleToLong.IFuncObjectDoubleDoubleToLong<A> func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncObjectDoubleDoubleToLong<A>(argTypeA, func, stringFunction));
    }
    
    public NodeFuncBooleanToLong put_b_l(final String name, final NodeFuncBooleanToLong.IFuncBooleanToLong func) {
        return this.putFunction(name, new NodeFuncBooleanToLong(name, func));
    }
    
    public NodeFuncBooleanToLong put_b_l(final String name, final NodeFuncBooleanToLong.IFuncBooleanToLong func, final StringFunctionBi stringFunction) {
        return this.putFunction(name, new NodeFuncBooleanToLong(func, stringFunction));
    }
    
    public NodeFuncBooleanBooleanToLong put_bb_l(final String name, final NodeFuncBooleanBooleanToLong.IFuncBooleanBooleanToLong func) {
        return this.putFunction(name, new NodeFuncBooleanBooleanToLong(name, func));
    }
    
    public NodeFuncBooleanBooleanToLong put_bb_l(final String name, final NodeFuncBooleanBooleanToLong.IFuncBooleanBooleanToLong func, final StringFunctionTri stringFunction) {
        return this.putFunction(name, new NodeFuncBooleanBooleanToLong(func, stringFunction));
    }
    
    public NodeFuncBooleanBooleanBooleanToLong put_bbb_l(final String name, final NodeFuncBooleanBooleanBooleanToLong.IFuncBooleanBooleanBooleanToLong func) {
        return this.putFunction(name, new NodeFuncBooleanBooleanBooleanToLong(name, func));
    }
    
    public NodeFuncBooleanBooleanBooleanToLong put_bbb_l(final String name, final NodeFuncBooleanBooleanBooleanToLong.IFuncBooleanBooleanBooleanToLong func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncBooleanBooleanBooleanToLong(func, stringFunction));
    }
    
    public NodeFuncBooleanBooleanBooleanBooleanToLong put_bbbb_l(final String name, final NodeFuncBooleanBooleanBooleanBooleanToLong.IFuncBooleanBooleanBooleanBooleanToLong func) {
        return this.putFunction(name, new NodeFuncBooleanBooleanBooleanBooleanToLong(name, func));
    }
    
    public NodeFuncBooleanBooleanBooleanBooleanToLong put_bbbb_l(final String name, final NodeFuncBooleanBooleanBooleanBooleanToLong.IFuncBooleanBooleanBooleanBooleanToLong func, final StringFunctionPenta stringFunction) {
        return this.putFunction(name, new NodeFuncBooleanBooleanBooleanBooleanToLong(func, stringFunction));
    }
    
    public <A> NodeFuncObjectBooleanToLong<A> put_ob_l(final String name, final Class<A> argTypeA, final NodeFuncObjectBooleanToLong.IFuncObjectBooleanToLong<A> func) {
        return this.putFunction(name, new NodeFuncObjectBooleanToLong<A>(name, argTypeA, func));
    }
    
    public <A> NodeFuncObjectBooleanToLong<A> put_ob_l(final String name, final Class<A> argTypeA, final NodeFuncObjectBooleanToLong.IFuncObjectBooleanToLong<A> func, final StringFunctionTri stringFunction) {
        return this.putFunction(name, new NodeFuncObjectBooleanToLong<A>(argTypeA, func, stringFunction));
    }
    
    public <A, R> NodeFuncObjectLongBooleanToObject<A, R> put_olb_o(final String name, final Class<A> argTypeA, final Class<R> returnType, final NodeFuncObjectLongBooleanToObject.IFuncObjectLongBooleanToObject<A, R> func) {
        return this.putFunction(name, new NodeFuncObjectLongBooleanToObject<A, R>(name, argTypeA, returnType, func));
    }
    
    public <A, R> NodeFuncObjectLongBooleanToObject<A, R> put_olb_o(final String name, final Class<A> argTypeA, final Class<R> returnType, final NodeFuncObjectLongBooleanToObject.IFuncObjectLongBooleanToObject<A, R> func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncObjectLongBooleanToObject<A, R>(argTypeA, returnType, func, stringFunction));
    }
    
    public <A> NodeFuncObjectBooleanBooleanToLong<A> put_obb_l(final String name, final Class<A> argTypeA, final NodeFuncObjectBooleanBooleanToLong.IFuncObjectBooleanBooleanToLong<A> func) {
        return this.putFunction(name, new NodeFuncObjectBooleanBooleanToLong<A>(name, argTypeA, func));
    }
    
    public <A> NodeFuncObjectBooleanBooleanToLong<A> put_obb_l(final String name, final Class<A> argTypeA, final NodeFuncObjectBooleanBooleanToLong.IFuncObjectBooleanBooleanToLong<A> func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncObjectBooleanBooleanToLong<A>(argTypeA, func, stringFunction));
    }
    
    public <A> NodeFuncObjectToLong<A> put_o_l(final String name, final Class<A> argTypeA, final NodeFuncObjectToLong.IFuncObjectToLong<A> func) {
        return this.putFunction(name, new NodeFuncObjectToLong<A>(name, argTypeA, func));
    }
    
    public <A> NodeFuncObjectToLong<A> put_o_l(final String name, final Class<A> argTypeA, final NodeFuncObjectToLong.IFuncObjectToLong<A> func, final StringFunctionBi stringFunction) {
        return this.putFunction(name, new NodeFuncObjectToLong<A>(argTypeA, func, stringFunction));
    }
    
    public <A, B> NodeFuncObjectObjectToLong<A, B> put_oo_l(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final NodeFuncObjectObjectToLong.IFuncObjectObjectToLong<A, B> func) {
        return this.putFunction(name, new NodeFuncObjectObjectToLong<A, B>(name, argTypeA, argTypeB, func));
    }
    
    public <A, B> NodeFuncObjectObjectToLong<A, B> put_oo_l(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final NodeFuncObjectObjectToLong.IFuncObjectObjectToLong<A, B> func, final StringFunctionTri stringFunction) {
        return this.putFunction(name, new NodeFuncObjectObjectToLong<A, B>(argTypeA, argTypeB, func, stringFunction));
    }
    
    public <A, B, C> NodeFuncObjectObjectObjectToLong<A, B, C> put_ooo_l(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final Class<C> argTypeC, final NodeFuncObjectObjectObjectToLong.IFuncObjectObjectObjectToLong<A, B, C> func) {
        return this.putFunction(name, new NodeFuncObjectObjectObjectToLong<A, B, C>(name, argTypeA, argTypeB, argTypeC, func));
    }
    
    public <A, B, C> NodeFuncObjectObjectObjectToLong<A, B, C> put_ooo_l(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final Class<C> argTypeC, final NodeFuncObjectObjectObjectToLong.IFuncObjectObjectObjectToLong<A, B, C> func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncObjectObjectObjectToLong<A, B, C>(argTypeA, argTypeB, argTypeC, func, stringFunction));
    }
    
    public <A, B, C, D> NodeFuncObjectObjectObjectObjectToLong<A, B, C, D> put_oooo_l(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final Class<C> argTypeC, final Class<D> argTypeD, final NodeFuncObjectObjectObjectObjectToLong.IFuncObjectObjectObjectObjectToLong<A, B, C, D> func) {
        return this.putFunction(name, new NodeFuncObjectObjectObjectObjectToLong<A, B, C, D>(name, argTypeA, argTypeB, argTypeC, argTypeD, func));
    }
    
    public <A, B, C, D> NodeFuncObjectObjectObjectObjectToLong<A, B, C, D> put_oooo_l(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final Class<C> argTypeC, final Class<D> argTypeD, final NodeFuncObjectObjectObjectObjectToLong.IFuncObjectObjectObjectObjectToLong<A, B, C, D> func, final StringFunctionPenta stringFunction) {
        return this.putFunction(name, new NodeFuncObjectObjectObjectObjectToLong<A, B, C, D>(argTypeA, argTypeB, argTypeC, argTypeD, func, stringFunction));
    }
    
    public <A, C, R> NodeFuncObjectLongObjectToObject<A, C, R> put_olo_o(final String name, final Class<A> argTypeA, final Class<C> argTypeC, final Class<R> returnType, final NodeFuncObjectLongObjectToObject.IFuncObjectLongObjectToObject<A, C, R> func) {
        return this.putFunction(name, new NodeFuncObjectLongObjectToObject<A, C, R>(name, argTypeA, argTypeC, returnType, func));
    }
    
    public <A, C, R> NodeFuncObjectLongObjectToObject<A, C, R> put_olo_o(final String name, final Class<A> argTypeA, final Class<C> argTypeC, final Class<R> returnType, final NodeFuncObjectLongObjectToObject.IFuncObjectLongObjectToObject<A, C, R> func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncObjectLongObjectToObject<A, C, R>(argTypeA, argTypeC, returnType, func, stringFunction));
    }
    
    public NodeFuncLongToDouble put_l_d(final String name, final NodeFuncLongToDouble.IFuncLongToDouble func) {
        return this.putFunction(name, new NodeFuncLongToDouble(name, func));
    }
    
    public NodeFuncLongToDouble put_l_d(final String name, final NodeFuncLongToDouble.IFuncLongToDouble func, final StringFunctionBi stringFunction) {
        return this.putFunction(name, new NodeFuncLongToDouble(func, stringFunction));
    }
    
    public NodeFuncLongLongToDouble put_ll_d(final String name, final NodeFuncLongLongToDouble.IFuncLongLongToDouble func) {
        return this.putFunction(name, new NodeFuncLongLongToDouble(name, func));
    }
    
    public NodeFuncLongLongToDouble put_ll_d(final String name, final NodeFuncLongLongToDouble.IFuncLongLongToDouble func, final StringFunctionTri stringFunction) {
        return this.putFunction(name, new NodeFuncLongLongToDouble(func, stringFunction));
    }
    
    public NodeFuncLongLongLongToDouble put_lll_d(final String name, final NodeFuncLongLongLongToDouble.IFuncLongLongLongToDouble func) {
        return this.putFunction(name, new NodeFuncLongLongLongToDouble(name, func));
    }
    
    public NodeFuncLongLongLongToDouble put_lll_d(final String name, final NodeFuncLongLongLongToDouble.IFuncLongLongLongToDouble func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncLongLongLongToDouble(func, stringFunction));
    }
    
    public NodeFuncLongLongLongLongToDouble put_llll_d(final String name, final NodeFuncLongLongLongLongToDouble.IFuncLongLongLongLongToDouble func) {
        return this.putFunction(name, new NodeFuncLongLongLongLongToDouble(name, func));
    }
    
    public NodeFuncLongLongLongLongToDouble put_llll_d(final String name, final NodeFuncLongLongLongLongToDouble.IFuncLongLongLongLongToDouble func, final StringFunctionPenta stringFunction) {
        return this.putFunction(name, new NodeFuncLongLongLongLongToDouble(func, stringFunction));
    }
    
    public <A> NodeFuncObjectLongToDouble<A> put_ol_d(final String name, final Class<A> argTypeA, final NodeFuncObjectLongToDouble.IFuncObjectLongToDouble<A> func) {
        return this.putFunction(name, new NodeFuncObjectLongToDouble<A>(name, argTypeA, func));
    }
    
    public <A> NodeFuncObjectLongToDouble<A> put_ol_d(final String name, final Class<A> argTypeA, final NodeFuncObjectLongToDouble.IFuncObjectLongToDouble<A> func, final StringFunctionTri stringFunction) {
        return this.putFunction(name, new NodeFuncObjectLongToDouble<A>(argTypeA, func, stringFunction));
    }
    
    public <A, R> NodeFuncObjectDoubleLongToObject<A, R> put_odl_o(final String name, final Class<A> argTypeA, final Class<R> returnType, final NodeFuncObjectDoubleLongToObject.IFuncObjectDoubleLongToObject<A, R> func) {
        return this.putFunction(name, new NodeFuncObjectDoubleLongToObject<A, R>(name, argTypeA, returnType, func));
    }
    
    public <A, R> NodeFuncObjectDoubleLongToObject<A, R> put_odl_o(final String name, final Class<A> argTypeA, final Class<R> returnType, final NodeFuncObjectDoubleLongToObject.IFuncObjectDoubleLongToObject<A, R> func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncObjectDoubleLongToObject<A, R>(argTypeA, returnType, func, stringFunction));
    }
    
    public <A> NodeFuncObjectLongLongToDouble<A> put_oll_d(final String name, final Class<A> argTypeA, final NodeFuncObjectLongLongToDouble.IFuncObjectLongLongToDouble<A> func) {
        return this.putFunction(name, new NodeFuncObjectLongLongToDouble<A>(name, argTypeA, func));
    }
    
    public <A> NodeFuncObjectLongLongToDouble<A> put_oll_d(final String name, final Class<A> argTypeA, final NodeFuncObjectLongLongToDouble.IFuncObjectLongLongToDouble<A> func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncObjectLongLongToDouble<A>(argTypeA, func, stringFunction));
    }
    
    public NodeFuncDoubleToDouble put_d_d(final String name, final NodeFuncDoubleToDouble.IFuncDoubleToDouble func) {
        return this.putFunction(name, new NodeFuncDoubleToDouble(name, func));
    }
    
    public NodeFuncDoubleToDouble put_d_d(final String name, final NodeFuncDoubleToDouble.IFuncDoubleToDouble func, final StringFunctionBi stringFunction) {
        return this.putFunction(name, new NodeFuncDoubleToDouble(func, stringFunction));
    }
    
    public NodeFuncDoubleDoubleToDouble put_dd_d(final String name, final NodeFuncDoubleDoubleToDouble.IFuncDoubleDoubleToDouble func) {
        return this.putFunction(name, new NodeFuncDoubleDoubleToDouble(name, func));
    }
    
    public NodeFuncDoubleDoubleToDouble put_dd_d(final String name, final NodeFuncDoubleDoubleToDouble.IFuncDoubleDoubleToDouble func, final StringFunctionTri stringFunction) {
        return this.putFunction(name, new NodeFuncDoubleDoubleToDouble(func, stringFunction));
    }
    
    public NodeFuncDoubleDoubleDoubleToDouble put_ddd_d(final String name, final NodeFuncDoubleDoubleDoubleToDouble.IFuncDoubleDoubleDoubleToDouble func) {
        return this.putFunction(name, new NodeFuncDoubleDoubleDoubleToDouble(name, func));
    }
    
    public NodeFuncDoubleDoubleDoubleToDouble put_ddd_d(final String name, final NodeFuncDoubleDoubleDoubleToDouble.IFuncDoubleDoubleDoubleToDouble func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncDoubleDoubleDoubleToDouble(func, stringFunction));
    }
    
    public NodeFuncDoubleDoubleDoubleDoubleToDouble put_dddd_d(final String name, final NodeFuncDoubleDoubleDoubleDoubleToDouble.IFuncDoubleDoubleDoubleDoubleToDouble func) {
        return this.putFunction(name, new NodeFuncDoubleDoubleDoubleDoubleToDouble(name, func));
    }
    
    public NodeFuncDoubleDoubleDoubleDoubleToDouble put_dddd_d(final String name, final NodeFuncDoubleDoubleDoubleDoubleToDouble.IFuncDoubleDoubleDoubleDoubleToDouble func, final StringFunctionPenta stringFunction) {
        return this.putFunction(name, new NodeFuncDoubleDoubleDoubleDoubleToDouble(func, stringFunction));
    }
    
    public <A> NodeFuncObjectDoubleToDouble<A> put_od_d(final String name, final Class<A> argTypeA, final NodeFuncObjectDoubleToDouble.IFuncObjectDoubleToDouble<A> func) {
        return this.putFunction(name, new NodeFuncObjectDoubleToDouble<A>(name, argTypeA, func));
    }
    
    public <A> NodeFuncObjectDoubleToDouble<A> put_od_d(final String name, final Class<A> argTypeA, final NodeFuncObjectDoubleToDouble.IFuncObjectDoubleToDouble<A> func, final StringFunctionTri stringFunction) {
        return this.putFunction(name, new NodeFuncObjectDoubleToDouble<A>(argTypeA, func, stringFunction));
    }
    
    public <A, R> NodeFuncObjectDoubleDoubleToObject<A, R> put_odd_o(final String name, final Class<A> argTypeA, final Class<R> returnType, final NodeFuncObjectDoubleDoubleToObject.IFuncObjectDoubleDoubleToObject<A, R> func) {
        return this.putFunction(name, new NodeFuncObjectDoubleDoubleToObject<A, R>(name, argTypeA, returnType, func));
    }
    
    public <A, R> NodeFuncObjectDoubleDoubleToObject<A, R> put_odd_o(final String name, final Class<A> argTypeA, final Class<R> returnType, final NodeFuncObjectDoubleDoubleToObject.IFuncObjectDoubleDoubleToObject<A, R> func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncObjectDoubleDoubleToObject<A, R>(argTypeA, returnType, func, stringFunction));
    }
    
    public <A> NodeFuncObjectDoubleDoubleToDouble<A> put_odd_d(final String name, final Class<A> argTypeA, final NodeFuncObjectDoubleDoubleToDouble.IFuncObjectDoubleDoubleToDouble<A> func) {
        return this.putFunction(name, new NodeFuncObjectDoubleDoubleToDouble<A>(name, argTypeA, func));
    }
    
    public <A> NodeFuncObjectDoubleDoubleToDouble<A> put_odd_d(final String name, final Class<A> argTypeA, final NodeFuncObjectDoubleDoubleToDouble.IFuncObjectDoubleDoubleToDouble<A> func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncObjectDoubleDoubleToDouble<A>(argTypeA, func, stringFunction));
    }
    
    public NodeFuncBooleanToDouble put_b_d(final String name, final NodeFuncBooleanToDouble.IFuncBooleanToDouble func) {
        return this.putFunction(name, new NodeFuncBooleanToDouble(name, func));
    }
    
    public NodeFuncBooleanToDouble put_b_d(final String name, final NodeFuncBooleanToDouble.IFuncBooleanToDouble func, final StringFunctionBi stringFunction) {
        return this.putFunction(name, new NodeFuncBooleanToDouble(func, stringFunction));
    }
    
    public NodeFuncBooleanBooleanToDouble put_bb_d(final String name, final NodeFuncBooleanBooleanToDouble.IFuncBooleanBooleanToDouble func) {
        return this.putFunction(name, new NodeFuncBooleanBooleanToDouble(name, func));
    }
    
    public NodeFuncBooleanBooleanToDouble put_bb_d(final String name, final NodeFuncBooleanBooleanToDouble.IFuncBooleanBooleanToDouble func, final StringFunctionTri stringFunction) {
        return this.putFunction(name, new NodeFuncBooleanBooleanToDouble(func, stringFunction));
    }
    
    public NodeFuncBooleanBooleanBooleanToDouble put_bbb_d(final String name, final NodeFuncBooleanBooleanBooleanToDouble.IFuncBooleanBooleanBooleanToDouble func) {
        return this.putFunction(name, new NodeFuncBooleanBooleanBooleanToDouble(name, func));
    }
    
    public NodeFuncBooleanBooleanBooleanToDouble put_bbb_d(final String name, final NodeFuncBooleanBooleanBooleanToDouble.IFuncBooleanBooleanBooleanToDouble func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncBooleanBooleanBooleanToDouble(func, stringFunction));
    }
    
    public NodeFuncBooleanBooleanBooleanBooleanToDouble put_bbbb_d(final String name, final NodeFuncBooleanBooleanBooleanBooleanToDouble.IFuncBooleanBooleanBooleanBooleanToDouble func) {
        return this.putFunction(name, new NodeFuncBooleanBooleanBooleanBooleanToDouble(name, func));
    }
    
    public NodeFuncBooleanBooleanBooleanBooleanToDouble put_bbbb_d(final String name, final NodeFuncBooleanBooleanBooleanBooleanToDouble.IFuncBooleanBooleanBooleanBooleanToDouble func, final StringFunctionPenta stringFunction) {
        return this.putFunction(name, new NodeFuncBooleanBooleanBooleanBooleanToDouble(func, stringFunction));
    }
    
    public <A> NodeFuncObjectBooleanToDouble<A> put_ob_d(final String name, final Class<A> argTypeA, final NodeFuncObjectBooleanToDouble.IFuncObjectBooleanToDouble<A> func) {
        return this.putFunction(name, new NodeFuncObjectBooleanToDouble<A>(name, argTypeA, func));
    }
    
    public <A> NodeFuncObjectBooleanToDouble<A> put_ob_d(final String name, final Class<A> argTypeA, final NodeFuncObjectBooleanToDouble.IFuncObjectBooleanToDouble<A> func, final StringFunctionTri stringFunction) {
        return this.putFunction(name, new NodeFuncObjectBooleanToDouble<A>(argTypeA, func, stringFunction));
    }
    
    public <A, R> NodeFuncObjectDoubleBooleanToObject<A, R> put_odb_o(final String name, final Class<A> argTypeA, final Class<R> returnType, final NodeFuncObjectDoubleBooleanToObject.IFuncObjectDoubleBooleanToObject<A, R> func) {
        return this.putFunction(name, new NodeFuncObjectDoubleBooleanToObject<A, R>(name, argTypeA, returnType, func));
    }
    
    public <A, R> NodeFuncObjectDoubleBooleanToObject<A, R> put_odb_o(final String name, final Class<A> argTypeA, final Class<R> returnType, final NodeFuncObjectDoubleBooleanToObject.IFuncObjectDoubleBooleanToObject<A, R> func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncObjectDoubleBooleanToObject<A, R>(argTypeA, returnType, func, stringFunction));
    }
    
    public <A> NodeFuncObjectBooleanBooleanToDouble<A> put_obb_d(final String name, final Class<A> argTypeA, final NodeFuncObjectBooleanBooleanToDouble.IFuncObjectBooleanBooleanToDouble<A> func) {
        return this.putFunction(name, new NodeFuncObjectBooleanBooleanToDouble<A>(name, argTypeA, func));
    }
    
    public <A> NodeFuncObjectBooleanBooleanToDouble<A> put_obb_d(final String name, final Class<A> argTypeA, final NodeFuncObjectBooleanBooleanToDouble.IFuncObjectBooleanBooleanToDouble<A> func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncObjectBooleanBooleanToDouble<A>(argTypeA, func, stringFunction));
    }
    
    public <A> NodeFuncObjectToDouble<A> put_o_d(final String name, final Class<A> argTypeA, final NodeFuncObjectToDouble.IFuncObjectToDouble<A> func) {
        return this.putFunction(name, new NodeFuncObjectToDouble<A>(name, argTypeA, func));
    }
    
    public <A> NodeFuncObjectToDouble<A> put_o_d(final String name, final Class<A> argTypeA, final NodeFuncObjectToDouble.IFuncObjectToDouble<A> func, final StringFunctionBi stringFunction) {
        return this.putFunction(name, new NodeFuncObjectToDouble<A>(argTypeA, func, stringFunction));
    }
    
    public <A, B> NodeFuncObjectObjectToDouble<A, B> put_oo_d(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final NodeFuncObjectObjectToDouble.IFuncObjectObjectToDouble<A, B> func) {
        return this.putFunction(name, new NodeFuncObjectObjectToDouble<A, B>(name, argTypeA, argTypeB, func));
    }
    
    public <A, B> NodeFuncObjectObjectToDouble<A, B> put_oo_d(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final NodeFuncObjectObjectToDouble.IFuncObjectObjectToDouble<A, B> func, final StringFunctionTri stringFunction) {
        return this.putFunction(name, new NodeFuncObjectObjectToDouble<A, B>(argTypeA, argTypeB, func, stringFunction));
    }
    
    public <A, B, C> NodeFuncObjectObjectObjectToDouble<A, B, C> put_ooo_d(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final Class<C> argTypeC, final NodeFuncObjectObjectObjectToDouble.IFuncObjectObjectObjectToDouble<A, B, C> func) {
        return this.putFunction(name, new NodeFuncObjectObjectObjectToDouble<A, B, C>(name, argTypeA, argTypeB, argTypeC, func));
    }
    
    public <A, B, C> NodeFuncObjectObjectObjectToDouble<A, B, C> put_ooo_d(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final Class<C> argTypeC, final NodeFuncObjectObjectObjectToDouble.IFuncObjectObjectObjectToDouble<A, B, C> func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncObjectObjectObjectToDouble<A, B, C>(argTypeA, argTypeB, argTypeC, func, stringFunction));
    }
    
    public <A, B, C, D> NodeFuncObjectObjectObjectObjectToDouble<A, B, C, D> put_oooo_d(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final Class<C> argTypeC, final Class<D> argTypeD, final NodeFuncObjectObjectObjectObjectToDouble.IFuncObjectObjectObjectObjectToDouble<A, B, C, D> func) {
        return this.putFunction(name, new NodeFuncObjectObjectObjectObjectToDouble<A, B, C, D>(name, argTypeA, argTypeB, argTypeC, argTypeD, func));
    }
    
    public <A, B, C, D> NodeFuncObjectObjectObjectObjectToDouble<A, B, C, D> put_oooo_d(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final Class<C> argTypeC, final Class<D> argTypeD, final NodeFuncObjectObjectObjectObjectToDouble.IFuncObjectObjectObjectObjectToDouble<A, B, C, D> func, final StringFunctionPenta stringFunction) {
        return this.putFunction(name, new NodeFuncObjectObjectObjectObjectToDouble<A, B, C, D>(argTypeA, argTypeB, argTypeC, argTypeD, func, stringFunction));
    }
    
    public <A, C, R> NodeFuncObjectDoubleObjectToObject<A, C, R> put_odo_o(final String name, final Class<A> argTypeA, final Class<C> argTypeC, final Class<R> returnType, final NodeFuncObjectDoubleObjectToObject.IFuncObjectDoubleObjectToObject<A, C, R> func) {
        return this.putFunction(name, new NodeFuncObjectDoubleObjectToObject<A, C, R>(name, argTypeA, argTypeC, returnType, func));
    }
    
    public <A, C, R> NodeFuncObjectDoubleObjectToObject<A, C, R> put_odo_o(final String name, final Class<A> argTypeA, final Class<C> argTypeC, final Class<R> returnType, final NodeFuncObjectDoubleObjectToObject.IFuncObjectDoubleObjectToObject<A, C, R> func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncObjectDoubleObjectToObject<A, C, R>(argTypeA, argTypeC, returnType, func, stringFunction));
    }
    
    public NodeFuncLongToBoolean put_l_b(final String name, final NodeFuncLongToBoolean.IFuncLongToBoolean func) {
        return this.putFunction(name, new NodeFuncLongToBoolean(name, func));
    }
    
    public NodeFuncLongToBoolean put_l_b(final String name, final NodeFuncLongToBoolean.IFuncLongToBoolean func, final StringFunctionBi stringFunction) {
        return this.putFunction(name, new NodeFuncLongToBoolean(func, stringFunction));
    }
    
    public NodeFuncLongLongToBoolean put_ll_b(final String name, final NodeFuncLongLongToBoolean.IFuncLongLongToBoolean func) {
        return this.putFunction(name, new NodeFuncLongLongToBoolean(name, func));
    }
    
    public NodeFuncLongLongToBoolean put_ll_b(final String name, final NodeFuncLongLongToBoolean.IFuncLongLongToBoolean func, final StringFunctionTri stringFunction) {
        return this.putFunction(name, new NodeFuncLongLongToBoolean(func, stringFunction));
    }
    
    public NodeFuncLongLongLongToBoolean put_lll_b(final String name, final NodeFuncLongLongLongToBoolean.IFuncLongLongLongToBoolean func) {
        return this.putFunction(name, new NodeFuncLongLongLongToBoolean(name, func));
    }
    
    public NodeFuncLongLongLongToBoolean put_lll_b(final String name, final NodeFuncLongLongLongToBoolean.IFuncLongLongLongToBoolean func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncLongLongLongToBoolean(func, stringFunction));
    }
    
    public NodeFuncLongLongLongLongToBoolean put_llll_b(final String name, final NodeFuncLongLongLongLongToBoolean.IFuncLongLongLongLongToBoolean func) {
        return this.putFunction(name, new NodeFuncLongLongLongLongToBoolean(name, func));
    }
    
    public NodeFuncLongLongLongLongToBoolean put_llll_b(final String name, final NodeFuncLongLongLongLongToBoolean.IFuncLongLongLongLongToBoolean func, final StringFunctionPenta stringFunction) {
        return this.putFunction(name, new NodeFuncLongLongLongLongToBoolean(func, stringFunction));
    }
    
    public <A> NodeFuncObjectLongToBoolean<A> put_ol_b(final String name, final Class<A> argTypeA, final NodeFuncObjectLongToBoolean.IFuncObjectLongToBoolean<A> func) {
        return this.putFunction(name, new NodeFuncObjectLongToBoolean<A>(name, argTypeA, func));
    }
    
    public <A> NodeFuncObjectLongToBoolean<A> put_ol_b(final String name, final Class<A> argTypeA, final NodeFuncObjectLongToBoolean.IFuncObjectLongToBoolean<A> func, final StringFunctionTri stringFunction) {
        return this.putFunction(name, new NodeFuncObjectLongToBoolean<A>(argTypeA, func, stringFunction));
    }
    
    public <A, R> NodeFuncObjectBooleanLongToObject<A, R> put_obl_o(final String name, final Class<A> argTypeA, final Class<R> returnType, final NodeFuncObjectBooleanLongToObject.IFuncObjectBooleanLongToObject<A, R> func) {
        return this.putFunction(name, new NodeFuncObjectBooleanLongToObject<A, R>(name, argTypeA, returnType, func));
    }
    
    public <A, R> NodeFuncObjectBooleanLongToObject<A, R> put_obl_o(final String name, final Class<A> argTypeA, final Class<R> returnType, final NodeFuncObjectBooleanLongToObject.IFuncObjectBooleanLongToObject<A, R> func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncObjectBooleanLongToObject<A, R>(argTypeA, returnType, func, stringFunction));
    }
    
    public <A> NodeFuncObjectLongLongToBoolean<A> put_oll_b(final String name, final Class<A> argTypeA, final NodeFuncObjectLongLongToBoolean.IFuncObjectLongLongToBoolean<A> func) {
        return this.putFunction(name, new NodeFuncObjectLongLongToBoolean<A>(name, argTypeA, func));
    }
    
    public <A> NodeFuncObjectLongLongToBoolean<A> put_oll_b(final String name, final Class<A> argTypeA, final NodeFuncObjectLongLongToBoolean.IFuncObjectLongLongToBoolean<A> func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncObjectLongLongToBoolean<A>(argTypeA, func, stringFunction));
    }
    
    public NodeFuncDoubleToBoolean put_d_b(final String name, final NodeFuncDoubleToBoolean.IFuncDoubleToBoolean func) {
        return this.putFunction(name, new NodeFuncDoubleToBoolean(name, func));
    }
    
    public NodeFuncDoubleToBoolean put_d_b(final String name, final NodeFuncDoubleToBoolean.IFuncDoubleToBoolean func, final StringFunctionBi stringFunction) {
        return this.putFunction(name, new NodeFuncDoubleToBoolean(func, stringFunction));
    }
    
    public NodeFuncDoubleDoubleToBoolean put_dd_b(final String name, final NodeFuncDoubleDoubleToBoolean.IFuncDoubleDoubleToBoolean func) {
        return this.putFunction(name, new NodeFuncDoubleDoubleToBoolean(name, func));
    }
    
    public NodeFuncDoubleDoubleToBoolean put_dd_b(final String name, final NodeFuncDoubleDoubleToBoolean.IFuncDoubleDoubleToBoolean func, final StringFunctionTri stringFunction) {
        return this.putFunction(name, new NodeFuncDoubleDoubleToBoolean(func, stringFunction));
    }
    
    public NodeFuncDoubleDoubleDoubleToBoolean put_ddd_b(final String name, final NodeFuncDoubleDoubleDoubleToBoolean.IFuncDoubleDoubleDoubleToBoolean func) {
        return this.putFunction(name, new NodeFuncDoubleDoubleDoubleToBoolean(name, func));
    }
    
    public NodeFuncDoubleDoubleDoubleToBoolean put_ddd_b(final String name, final NodeFuncDoubleDoubleDoubleToBoolean.IFuncDoubleDoubleDoubleToBoolean func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncDoubleDoubleDoubleToBoolean(func, stringFunction));
    }
    
    public NodeFuncDoubleDoubleDoubleDoubleToBoolean put_dddd_b(final String name, final NodeFuncDoubleDoubleDoubleDoubleToBoolean.IFuncDoubleDoubleDoubleDoubleToBoolean func) {
        return this.putFunction(name, new NodeFuncDoubleDoubleDoubleDoubleToBoolean(name, func));
    }
    
    public NodeFuncDoubleDoubleDoubleDoubleToBoolean put_dddd_b(final String name, final NodeFuncDoubleDoubleDoubleDoubleToBoolean.IFuncDoubleDoubleDoubleDoubleToBoolean func, final StringFunctionPenta stringFunction) {
        return this.putFunction(name, new NodeFuncDoubleDoubleDoubleDoubleToBoolean(func, stringFunction));
    }
    
    public <A> NodeFuncObjectDoubleToBoolean<A> put_od_b(final String name, final Class<A> argTypeA, final NodeFuncObjectDoubleToBoolean.IFuncObjectDoubleToBoolean<A> func) {
        return this.putFunction(name, new NodeFuncObjectDoubleToBoolean<A>(name, argTypeA, func));
    }
    
    public <A> NodeFuncObjectDoubleToBoolean<A> put_od_b(final String name, final Class<A> argTypeA, final NodeFuncObjectDoubleToBoolean.IFuncObjectDoubleToBoolean<A> func, final StringFunctionTri stringFunction) {
        return this.putFunction(name, new NodeFuncObjectDoubleToBoolean<A>(argTypeA, func, stringFunction));
    }
    
    public <A, R> NodeFuncObjectBooleanDoubleToObject<A, R> put_obd_o(final String name, final Class<A> argTypeA, final Class<R> returnType, final NodeFuncObjectBooleanDoubleToObject.IFuncObjectBooleanDoubleToObject<A, R> func) {
        return this.putFunction(name, new NodeFuncObjectBooleanDoubleToObject<A, R>(name, argTypeA, returnType, func));
    }
    
    public <A, R> NodeFuncObjectBooleanDoubleToObject<A, R> put_obd_o(final String name, final Class<A> argTypeA, final Class<R> returnType, final NodeFuncObjectBooleanDoubleToObject.IFuncObjectBooleanDoubleToObject<A, R> func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncObjectBooleanDoubleToObject<A, R>(argTypeA, returnType, func, stringFunction));
    }
    
    public <A> NodeFuncObjectDoubleDoubleToBoolean<A> put_odd_b(final String name, final Class<A> argTypeA, final NodeFuncObjectDoubleDoubleToBoolean.IFuncObjectDoubleDoubleToBoolean<A> func) {
        return this.putFunction(name, new NodeFuncObjectDoubleDoubleToBoolean<A>(name, argTypeA, func));
    }
    
    public <A> NodeFuncObjectDoubleDoubleToBoolean<A> put_odd_b(final String name, final Class<A> argTypeA, final NodeFuncObjectDoubleDoubleToBoolean.IFuncObjectDoubleDoubleToBoolean<A> func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncObjectDoubleDoubleToBoolean<A>(argTypeA, func, stringFunction));
    }
    
    public NodeFuncBooleanToBoolean put_b_b(final String name, final NodeFuncBooleanToBoolean.IFuncBooleanToBoolean func) {
        return this.putFunction(name, new NodeFuncBooleanToBoolean(name, func));
    }
    
    public NodeFuncBooleanToBoolean put_b_b(final String name, final NodeFuncBooleanToBoolean.IFuncBooleanToBoolean func, final StringFunctionBi stringFunction) {
        return this.putFunction(name, new NodeFuncBooleanToBoolean(func, stringFunction));
    }
    
    public NodeFuncBooleanBooleanToBoolean put_bb_b(final String name, final NodeFuncBooleanBooleanToBoolean.IFuncBooleanBooleanToBoolean func) {
        return this.putFunction(name, new NodeFuncBooleanBooleanToBoolean(name, func));
    }
    
    public NodeFuncBooleanBooleanToBoolean put_bb_b(final String name, final NodeFuncBooleanBooleanToBoolean.IFuncBooleanBooleanToBoolean func, final StringFunctionTri stringFunction) {
        return this.putFunction(name, new NodeFuncBooleanBooleanToBoolean(func, stringFunction));
    }
    
    public NodeFuncBooleanBooleanBooleanToBoolean put_bbb_b(final String name, final NodeFuncBooleanBooleanBooleanToBoolean.IFuncBooleanBooleanBooleanToBoolean func) {
        return this.putFunction(name, new NodeFuncBooleanBooleanBooleanToBoolean(name, func));
    }
    
    public NodeFuncBooleanBooleanBooleanToBoolean put_bbb_b(final String name, final NodeFuncBooleanBooleanBooleanToBoolean.IFuncBooleanBooleanBooleanToBoolean func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncBooleanBooleanBooleanToBoolean(func, stringFunction));
    }
    
    public NodeFuncBooleanBooleanBooleanBooleanToBoolean put_bbbb_b(final String name, final NodeFuncBooleanBooleanBooleanBooleanToBoolean.IFuncBooleanBooleanBooleanBooleanToBoolean func) {
        return this.putFunction(name, new NodeFuncBooleanBooleanBooleanBooleanToBoolean(name, func));
    }
    
    public NodeFuncBooleanBooleanBooleanBooleanToBoolean put_bbbb_b(final String name, final NodeFuncBooleanBooleanBooleanBooleanToBoolean.IFuncBooleanBooleanBooleanBooleanToBoolean func, final StringFunctionPenta stringFunction) {
        return this.putFunction(name, new NodeFuncBooleanBooleanBooleanBooleanToBoolean(func, stringFunction));
    }
    
    public <A> NodeFuncObjectBooleanToBoolean<A> put_ob_b(final String name, final Class<A> argTypeA, final NodeFuncObjectBooleanToBoolean.IFuncObjectBooleanToBoolean<A> func) {
        return this.putFunction(name, new NodeFuncObjectBooleanToBoolean<A>(name, argTypeA, func));
    }
    
    public <A> NodeFuncObjectBooleanToBoolean<A> put_ob_b(final String name, final Class<A> argTypeA, final NodeFuncObjectBooleanToBoolean.IFuncObjectBooleanToBoolean<A> func, final StringFunctionTri stringFunction) {
        return this.putFunction(name, new NodeFuncObjectBooleanToBoolean<A>(argTypeA, func, stringFunction));
    }
    
    public <A, R> NodeFuncObjectBooleanBooleanToObject<A, R> put_obb_o(final String name, final Class<A> argTypeA, final Class<R> returnType, final NodeFuncObjectBooleanBooleanToObject.IFuncObjectBooleanBooleanToObject<A, R> func) {
        return this.putFunction(name, new NodeFuncObjectBooleanBooleanToObject<A, R>(name, argTypeA, returnType, func));
    }
    
    public <A, R> NodeFuncObjectBooleanBooleanToObject<A, R> put_obb_o(final String name, final Class<A> argTypeA, final Class<R> returnType, final NodeFuncObjectBooleanBooleanToObject.IFuncObjectBooleanBooleanToObject<A, R> func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncObjectBooleanBooleanToObject<A, R>(argTypeA, returnType, func, stringFunction));
    }
    
    public <A> NodeFuncObjectBooleanBooleanToBoolean<A> put_obb_b(final String name, final Class<A> argTypeA, final NodeFuncObjectBooleanBooleanToBoolean.IFuncObjectBooleanBooleanToBoolean<A> func) {
        return this.putFunction(name, new NodeFuncObjectBooleanBooleanToBoolean<A>(name, argTypeA, func));
    }
    
    public <A> NodeFuncObjectBooleanBooleanToBoolean<A> put_obb_b(final String name, final Class<A> argTypeA, final NodeFuncObjectBooleanBooleanToBoolean.IFuncObjectBooleanBooleanToBoolean<A> func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncObjectBooleanBooleanToBoolean<A>(argTypeA, func, stringFunction));
    }
    
    public <A> NodeFuncObjectToBoolean<A> put_o_b(final String name, final Class<A> argTypeA, final NodeFuncObjectToBoolean.IFuncObjectToBoolean<A> func) {
        return this.putFunction(name, new NodeFuncObjectToBoolean<A>(name, argTypeA, func));
    }
    
    public <A> NodeFuncObjectToBoolean<A> put_o_b(final String name, final Class<A> argTypeA, final NodeFuncObjectToBoolean.IFuncObjectToBoolean<A> func, final StringFunctionBi stringFunction) {
        return this.putFunction(name, new NodeFuncObjectToBoolean<A>(argTypeA, func, stringFunction));
    }
    
    public <A, B> NodeFuncObjectObjectToBoolean<A, B> put_oo_b(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final NodeFuncObjectObjectToBoolean.IFuncObjectObjectToBoolean<A, B> func) {
        return this.putFunction(name, new NodeFuncObjectObjectToBoolean<A, B>(name, argTypeA, argTypeB, func));
    }
    
    public <A, B> NodeFuncObjectObjectToBoolean<A, B> put_oo_b(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final NodeFuncObjectObjectToBoolean.IFuncObjectObjectToBoolean<A, B> func, final StringFunctionTri stringFunction) {
        return this.putFunction(name, new NodeFuncObjectObjectToBoolean<A, B>(argTypeA, argTypeB, func, stringFunction));
    }
    
    public <A, B, C> NodeFuncObjectObjectObjectToBoolean<A, B, C> put_ooo_b(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final Class<C> argTypeC, final NodeFuncObjectObjectObjectToBoolean.IFuncObjectObjectObjectToBoolean<A, B, C> func) {
        return this.putFunction(name, new NodeFuncObjectObjectObjectToBoolean<A, B, C>(name, argTypeA, argTypeB, argTypeC, func));
    }
    
    public <A, B, C> NodeFuncObjectObjectObjectToBoolean<A, B, C> put_ooo_b(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final Class<C> argTypeC, final NodeFuncObjectObjectObjectToBoolean.IFuncObjectObjectObjectToBoolean<A, B, C> func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncObjectObjectObjectToBoolean<A, B, C>(argTypeA, argTypeB, argTypeC, func, stringFunction));
    }
    
    public <A, B, C, D> NodeFuncObjectObjectObjectObjectToBoolean<A, B, C, D> put_oooo_b(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final Class<C> argTypeC, final Class<D> argTypeD, final NodeFuncObjectObjectObjectObjectToBoolean.IFuncObjectObjectObjectObjectToBoolean<A, B, C, D> func) {
        return this.putFunction(name, new NodeFuncObjectObjectObjectObjectToBoolean<A, B, C, D>(name, argTypeA, argTypeB, argTypeC, argTypeD, func));
    }
    
    public <A, B, C, D> NodeFuncObjectObjectObjectObjectToBoolean<A, B, C, D> put_oooo_b(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final Class<C> argTypeC, final Class<D> argTypeD, final NodeFuncObjectObjectObjectObjectToBoolean.IFuncObjectObjectObjectObjectToBoolean<A, B, C, D> func, final StringFunctionPenta stringFunction) {
        return this.putFunction(name, new NodeFuncObjectObjectObjectObjectToBoolean<A, B, C, D>(argTypeA, argTypeB, argTypeC, argTypeD, func, stringFunction));
    }
    
    public <A, C, R> NodeFuncObjectBooleanObjectToObject<A, C, R> put_obo_o(final String name, final Class<A> argTypeA, final Class<C> argTypeC, final Class<R> returnType, final NodeFuncObjectBooleanObjectToObject.IFuncObjectBooleanObjectToObject<A, C, R> func) {
        return this.putFunction(name, new NodeFuncObjectBooleanObjectToObject<A, C, R>(name, argTypeA, argTypeC, returnType, func));
    }
    
    public <A, C, R> NodeFuncObjectBooleanObjectToObject<A, C, R> put_obo_o(final String name, final Class<A> argTypeA, final Class<C> argTypeC, final Class<R> returnType, final NodeFuncObjectBooleanObjectToObject.IFuncObjectBooleanObjectToObject<A, C, R> func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncObjectBooleanObjectToObject<A, C, R>(argTypeA, argTypeC, returnType, func, stringFunction));
    }
    
    public <R> NodeFuncLongToObject<R> put_l_o(final String name, final Class<R> returnType, final NodeFuncLongToObject.IFuncLongToObject<R> func) {
        return this.putFunction(name, new NodeFuncLongToObject<R>(name, returnType, func));
    }
    
    public <R> NodeFuncLongToObject<R> put_l_o(final String name, final Class<R> returnType, final NodeFuncLongToObject.IFuncLongToObject<R> func, final StringFunctionBi stringFunction) {
        return this.putFunction(name, new NodeFuncLongToObject<R>(returnType, func, stringFunction));
    }
    
    public <R> NodeFuncLongLongToObject<R> put_ll_o(final String name, final Class<R> returnType, final NodeFuncLongLongToObject.IFuncLongLongToObject<R> func) {
        return this.putFunction(name, new NodeFuncLongLongToObject<R>(name, returnType, func));
    }
    
    public <R> NodeFuncLongLongToObject<R> put_ll_o(final String name, final Class<R> returnType, final NodeFuncLongLongToObject.IFuncLongLongToObject<R> func, final StringFunctionTri stringFunction) {
        return this.putFunction(name, new NodeFuncLongLongToObject<R>(returnType, func, stringFunction));
    }
    
    public <R> NodeFuncLongLongLongToObject<R> put_lll_o(final String name, final Class<R> returnType, final NodeFuncLongLongLongToObject.IFuncLongLongLongToObject<R> func) {
        return this.putFunction(name, new NodeFuncLongLongLongToObject<R>(name, returnType, func));
    }
    
    public <R> NodeFuncLongLongLongToObject<R> put_lll_o(final String name, final Class<R> returnType, final NodeFuncLongLongLongToObject.IFuncLongLongLongToObject<R> func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncLongLongLongToObject<R>(returnType, func, stringFunction));
    }
    
    public <R> NodeFuncLongLongLongLongToObject<R> put_llll_o(final String name, final Class<R> returnType, final NodeFuncLongLongLongLongToObject.IFuncLongLongLongLongToObject<R> func) {
        return this.putFunction(name, new NodeFuncLongLongLongLongToObject<R>(name, returnType, func));
    }
    
    public <R> NodeFuncLongLongLongLongToObject<R> put_llll_o(final String name, final Class<R> returnType, final NodeFuncLongLongLongLongToObject.IFuncLongLongLongLongToObject<R> func, final StringFunctionPenta stringFunction) {
        return this.putFunction(name, new NodeFuncLongLongLongLongToObject<R>(returnType, func, stringFunction));
    }
    
    public <A, R> NodeFuncObjectLongToObject<A, R> put_ol_o(final String name, final Class<A> argTypeA, final Class<R> returnType, final NodeFuncObjectLongToObject.IFuncObjectLongToObject<A, R> func) {
        return this.putFunction(name, new NodeFuncObjectLongToObject<A, R>(name, argTypeA, returnType, func));
    }
    
    public <A, R> NodeFuncObjectLongToObject<A, R> put_ol_o(final String name, final Class<A> argTypeA, final Class<R> returnType, final NodeFuncObjectLongToObject.IFuncObjectLongToObject<A, R> func, final StringFunctionTri stringFunction) {
        return this.putFunction(name, new NodeFuncObjectLongToObject<A, R>(argTypeA, returnType, func, stringFunction));
    }
    
    public <A, B, R> NodeFuncObjectObjectLongToObject<A, B, R> put_ool_o(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final Class<R> returnType, final NodeFuncObjectObjectLongToObject.IFuncObjectObjectLongToObject<A, B, R> func) {
        return this.putFunction(name, new NodeFuncObjectObjectLongToObject<A, B, R>(name, argTypeA, argTypeB, returnType, func));
    }
    
    public <A, B, R> NodeFuncObjectObjectLongToObject<A, B, R> put_ool_o(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final Class<R> returnType, final NodeFuncObjectObjectLongToObject.IFuncObjectObjectLongToObject<A, B, R> func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncObjectObjectLongToObject<A, B, R>(argTypeA, argTypeB, returnType, func, stringFunction));
    }
    
    public <R> NodeFuncDoubleToObject<R> put_d_o(final String name, final Class<R> returnType, final NodeFuncDoubleToObject.IFuncDoubleToObject<R> func) {
        return this.putFunction(name, new NodeFuncDoubleToObject<R>(name, returnType, func));
    }
    
    public <R> NodeFuncDoubleToObject<R> put_d_o(final String name, final Class<R> returnType, final NodeFuncDoubleToObject.IFuncDoubleToObject<R> func, final StringFunctionBi stringFunction) {
        return this.putFunction(name, new NodeFuncDoubleToObject<R>(returnType, func, stringFunction));
    }
    
    public <R> NodeFuncDoubleDoubleToObject<R> put_dd_o(final String name, final Class<R> returnType, final NodeFuncDoubleDoubleToObject.IFuncDoubleDoubleToObject<R> func) {
        return this.putFunction(name, new NodeFuncDoubleDoubleToObject<R>(name, returnType, func));
    }
    
    public <R> NodeFuncDoubleDoubleToObject<R> put_dd_o(final String name, final Class<R> returnType, final NodeFuncDoubleDoubleToObject.IFuncDoubleDoubleToObject<R> func, final StringFunctionTri stringFunction) {
        return this.putFunction(name, new NodeFuncDoubleDoubleToObject<R>(returnType, func, stringFunction));
    }
    
    public <R> NodeFuncDoubleDoubleDoubleToObject<R> put_ddd_o(final String name, final Class<R> returnType, final NodeFuncDoubleDoubleDoubleToObject.IFuncDoubleDoubleDoubleToObject<R> func) {
        return this.putFunction(name, new NodeFuncDoubleDoubleDoubleToObject<R>(name, returnType, func));
    }
    
    public <R> NodeFuncDoubleDoubleDoubleToObject<R> put_ddd_o(final String name, final Class<R> returnType, final NodeFuncDoubleDoubleDoubleToObject.IFuncDoubleDoubleDoubleToObject<R> func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncDoubleDoubleDoubleToObject<R>(returnType, func, stringFunction));
    }
    
    public <R> NodeFuncDoubleDoubleDoubleDoubleToObject<R> put_dddd_o(final String name, final Class<R> returnType, final NodeFuncDoubleDoubleDoubleDoubleToObject.IFuncDoubleDoubleDoubleDoubleToObject<R> func) {
        return this.putFunction(name, new NodeFuncDoubleDoubleDoubleDoubleToObject<R>(name, returnType, func));
    }
    
    public <R> NodeFuncDoubleDoubleDoubleDoubleToObject<R> put_dddd_o(final String name, final Class<R> returnType, final NodeFuncDoubleDoubleDoubleDoubleToObject.IFuncDoubleDoubleDoubleDoubleToObject<R> func, final StringFunctionPenta stringFunction) {
        return this.putFunction(name, new NodeFuncDoubleDoubleDoubleDoubleToObject<R>(returnType, func, stringFunction));
    }
    
    public <A, R> NodeFuncObjectDoubleToObject<A, R> put_od_o(final String name, final Class<A> argTypeA, final Class<R> returnType, final NodeFuncObjectDoubleToObject.IFuncObjectDoubleToObject<A, R> func) {
        return this.putFunction(name, new NodeFuncObjectDoubleToObject<A, R>(name, argTypeA, returnType, func));
    }
    
    public <A, R> NodeFuncObjectDoubleToObject<A, R> put_od_o(final String name, final Class<A> argTypeA, final Class<R> returnType, final NodeFuncObjectDoubleToObject.IFuncObjectDoubleToObject<A, R> func, final StringFunctionTri stringFunction) {
        return this.putFunction(name, new NodeFuncObjectDoubleToObject<A, R>(argTypeA, returnType, func, stringFunction));
    }
    
    public <A, B, R> NodeFuncObjectObjectDoubleToObject<A, B, R> put_ood_o(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final Class<R> returnType, final NodeFuncObjectObjectDoubleToObject.IFuncObjectObjectDoubleToObject<A, B, R> func) {
        return this.putFunction(name, new NodeFuncObjectObjectDoubleToObject<A, B, R>(name, argTypeA, argTypeB, returnType, func));
    }
    
    public <A, B, R> NodeFuncObjectObjectDoubleToObject<A, B, R> put_ood_o(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final Class<R> returnType, final NodeFuncObjectObjectDoubleToObject.IFuncObjectObjectDoubleToObject<A, B, R> func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncObjectObjectDoubleToObject<A, B, R>(argTypeA, argTypeB, returnType, func, stringFunction));
    }
    
    public <R> NodeFuncBooleanToObject<R> put_b_o(final String name, final Class<R> returnType, final NodeFuncBooleanToObject.IFuncBooleanToObject<R> func) {
        return this.putFunction(name, new NodeFuncBooleanToObject<R>(name, returnType, func));
    }
    
    public <R> NodeFuncBooleanToObject<R> put_b_o(final String name, final Class<R> returnType, final NodeFuncBooleanToObject.IFuncBooleanToObject<R> func, final StringFunctionBi stringFunction) {
        return this.putFunction(name, new NodeFuncBooleanToObject<R>(returnType, func, stringFunction));
    }
    
    public <R> NodeFuncBooleanBooleanToObject<R> put_bb_o(final String name, final Class<R> returnType, final NodeFuncBooleanBooleanToObject.IFuncBooleanBooleanToObject<R> func) {
        return this.putFunction(name, new NodeFuncBooleanBooleanToObject<R>(name, returnType, func));
    }
    
    public <R> NodeFuncBooleanBooleanToObject<R> put_bb_o(final String name, final Class<R> returnType, final NodeFuncBooleanBooleanToObject.IFuncBooleanBooleanToObject<R> func, final StringFunctionTri stringFunction) {
        return this.putFunction(name, new NodeFuncBooleanBooleanToObject<R>(returnType, func, stringFunction));
    }
    
    public <R> NodeFuncBooleanBooleanBooleanToObject<R> put_bbb_o(final String name, final Class<R> returnType, final NodeFuncBooleanBooleanBooleanToObject.IFuncBooleanBooleanBooleanToObject<R> func) {
        return this.putFunction(name, new NodeFuncBooleanBooleanBooleanToObject<R>(name, returnType, func));
    }
    
    public <R> NodeFuncBooleanBooleanBooleanToObject<R> put_bbb_o(final String name, final Class<R> returnType, final NodeFuncBooleanBooleanBooleanToObject.IFuncBooleanBooleanBooleanToObject<R> func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncBooleanBooleanBooleanToObject<R>(returnType, func, stringFunction));
    }
    
    public <R> NodeFuncBooleanBooleanBooleanBooleanToObject<R> put_bbbb_o(final String name, final Class<R> returnType, final NodeFuncBooleanBooleanBooleanBooleanToObject.IFuncBooleanBooleanBooleanBooleanToObject<R> func) {
        return this.putFunction(name, new NodeFuncBooleanBooleanBooleanBooleanToObject<R>(name, returnType, func));
    }
    
    public <R> NodeFuncBooleanBooleanBooleanBooleanToObject<R> put_bbbb_o(final String name, final Class<R> returnType, final NodeFuncBooleanBooleanBooleanBooleanToObject.IFuncBooleanBooleanBooleanBooleanToObject<R> func, final StringFunctionPenta stringFunction) {
        return this.putFunction(name, new NodeFuncBooleanBooleanBooleanBooleanToObject<R>(returnType, func, stringFunction));
    }
    
    public <A, R> NodeFuncObjectBooleanToObject<A, R> put_ob_o(final String name, final Class<A> argTypeA, final Class<R> returnType, final NodeFuncObjectBooleanToObject.IFuncObjectBooleanToObject<A, R> func) {
        return this.putFunction(name, new NodeFuncObjectBooleanToObject<A, R>(name, argTypeA, returnType, func));
    }
    
    public <A, R> NodeFuncObjectBooleanToObject<A, R> put_ob_o(final String name, final Class<A> argTypeA, final Class<R> returnType, final NodeFuncObjectBooleanToObject.IFuncObjectBooleanToObject<A, R> func, final StringFunctionTri stringFunction) {
        return this.putFunction(name, new NodeFuncObjectBooleanToObject<A, R>(argTypeA, returnType, func, stringFunction));
    }
    
    public <A, B, R> NodeFuncObjectObjectBooleanToObject<A, B, R> put_oob_o(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final Class<R> returnType, final NodeFuncObjectObjectBooleanToObject.IFuncObjectObjectBooleanToObject<A, B, R> func) {
        return this.putFunction(name, new NodeFuncObjectObjectBooleanToObject<A, B, R>(name, argTypeA, argTypeB, returnType, func));
    }
    
    public <A, B, R> NodeFuncObjectObjectBooleanToObject<A, B, R> put_oob_o(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final Class<R> returnType, final NodeFuncObjectObjectBooleanToObject.IFuncObjectObjectBooleanToObject<A, B, R> func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncObjectObjectBooleanToObject<A, B, R>(argTypeA, argTypeB, returnType, func, stringFunction));
    }
    
    public <A, R> NodeFuncObjectToObject<A, R> put_o_o(final String name, final Class<A> argTypeA, final Class<R> returnType, final NodeFuncObjectToObject.IFuncObjectToObject<A, R> func) {
        return this.putFunction(name, new NodeFuncObjectToObject<A, R>(name, argTypeA, returnType, func));
    }
    
    public <A, R> NodeFuncObjectToObject<A, R> put_o_o(final String name, final Class<A> argTypeA, final Class<R> returnType, final NodeFuncObjectToObject.IFuncObjectToObject<A, R> func, final StringFunctionBi stringFunction) {
        return this.putFunction(name, new NodeFuncObjectToObject<A, R>(argTypeA, returnType, func, stringFunction));
    }
    
    public <A, B, R> NodeFuncObjectObjectToObject<A, B, R> put_oo_o(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final Class<R> returnType, final NodeFuncObjectObjectToObject.IFuncObjectObjectToObject<A, B, R> func) {
        return this.putFunction(name, new NodeFuncObjectObjectToObject<A, B, R>(name, argTypeA, argTypeB, returnType, func));
    }
    
    public <A, B, R> NodeFuncObjectObjectToObject<A, B, R> put_oo_o(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final Class<R> returnType, final NodeFuncObjectObjectToObject.IFuncObjectObjectToObject<A, B, R> func, final StringFunctionTri stringFunction) {
        return this.putFunction(name, new NodeFuncObjectObjectToObject<A, B, R>(argTypeA, argTypeB, returnType, func, stringFunction));
    }
    
    public <A, B, C, R> NodeFuncObjectObjectObjectToObject<A, B, C, R> put_ooo_o(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final Class<C> argTypeC, final Class<R> returnType, final NodeFuncObjectObjectObjectToObject.IFuncObjectObjectObjectToObject<A, B, C, R> func) {
        return this.putFunction(name, new NodeFuncObjectObjectObjectToObject<A, B, C, R>(name, argTypeA, argTypeB, argTypeC, returnType, func));
    }
    
    public <A, B, C, R> NodeFuncObjectObjectObjectToObject<A, B, C, R> put_ooo_o(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final Class<C> argTypeC, final Class<R> returnType, final NodeFuncObjectObjectObjectToObject.IFuncObjectObjectObjectToObject<A, B, C, R> func, final StringFunctionQuad stringFunction) {
        return this.putFunction(name, new NodeFuncObjectObjectObjectToObject<A, B, C, R>(argTypeA, argTypeB, argTypeC, returnType, func, stringFunction));
    }
    
    public <A, B, C, D, R> NodeFuncObjectObjectObjectObjectToObject<A, B, C, D, R> put_oooo_o(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final Class<C> argTypeC, final Class<D> argTypeD, final Class<R> returnType, final NodeFuncObjectObjectObjectObjectToObject.IFuncObjectObjectObjectObjectToObject<A, B, C, D, R> func) {
        return this.putFunction(name, new NodeFuncObjectObjectObjectObjectToObject<A, B, C, D, R>(name, argTypeA, argTypeB, argTypeC, argTypeD, returnType, func));
    }
    
    public <A, B, C, D, R> NodeFuncObjectObjectObjectObjectToObject<A, B, C, D, R> put_oooo_o(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final Class<C> argTypeC, final Class<D> argTypeD, final Class<R> returnType, final NodeFuncObjectObjectObjectObjectToObject.IFuncObjectObjectObjectObjectToObject<A, B, C, D, R> func, final StringFunctionPenta stringFunction) {
        return this.putFunction(name, new NodeFuncObjectObjectObjectObjectToObject<A, B, C, D, R>(argTypeA, argTypeB, argTypeC, argTypeD, returnType, func, stringFunction));
    }
}
