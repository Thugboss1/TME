// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.ingredients.implementations;

import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007" }, d2 = { "Lnet/modcrafters/mclib/ingredients/implementations/EnergyIngredient;", "Lnet/modcrafters/mclib/ingredients/implementations/BaseEnergyIngredient;", "amount", "", "(I)V", "getAmount", "()I", "tesla-core-lib" })
public final class EnergyIngredient extends BaseEnergyIngredient
{
    private final int amount;
    
    @Override
    public int getAmount() {
        return this.amount;
    }
    
    public EnergyIngredient(final int amount) {
        this.amount = amount;
    }
}
