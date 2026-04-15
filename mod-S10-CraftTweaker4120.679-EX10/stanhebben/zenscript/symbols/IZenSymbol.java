// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.symbols;

import java.util.Collections;
import stanhebben.zenscript.dump.types.DumpDummy;
import stanhebben.zenscript.dump.IDumpable;
import java.util.List;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.dump.IDumpConvertable;

public interface IZenSymbol extends IDumpConvertable
{
    IPartialExpression instance(final ZenPosition p0);
    
    default List<? extends IDumpable> asDumpedObject() {
        return Collections.singletonList(new DumpDummy(this));
    }
}
