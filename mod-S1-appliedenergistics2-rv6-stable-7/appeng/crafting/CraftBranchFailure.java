// 
// Decompiled by Procyon v0.6.0
// 

package appeng.crafting;

import appeng.api.storage.data.IAEItemStack;

public class CraftBranchFailure extends Exception
{
    private static final long serialVersionUID = 654603652836724823L;
    private final IAEItemStack missing;
    
    public CraftBranchFailure(final IAEItemStack what, final long howMany) {
        super("Failed: " + what.getItem().func_77658_a() + " x " + howMany);
        (this.missing = what.copy()).setStackSize(howMany);
    }
}
