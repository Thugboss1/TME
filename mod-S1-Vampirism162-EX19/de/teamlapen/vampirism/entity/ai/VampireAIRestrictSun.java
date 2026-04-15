// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.ai;

import net.minecraft.world.biome.Biome;
import de.teamlapen.vampirism.tileentity.TileTotem;
import de.teamlapen.vampirism.api.VampirismAPI;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.entity.ai.EntityAIBase;
import de.teamlapen.vampirism.api.entity.vampire.IVampire;
import net.minecraft.entity.EntityCreature;

public class VampireAIRestrictSun<T extends EntityCreature & IVampire> extends EntityAIBase
{
    private final T vampire;
    private boolean cache;
    
    public VampireAIRestrictSun(final T creature) {
        this.cache = false;
        this.vampire = creature;
    }
    
    public void func_75251_c() {
        ((PathNavigateGround)this.vampire.func_70661_as()).func_179685_e(false);
    }
    
    public boolean func_75250_a() {
        if (this.vampire.field_70173_aa % 10 == 3) {
            final Biome biome = this.vampire.func_130014_f_().func_180494_b(this.vampire.func_180425_c());
            this.cache = (VampirismAPI.sundamageRegistry().getSundamageInDim(this.vampire.func_130014_f_().field_73011_w.getDimension()) && VampirismAPI.sundamageRegistry().getSundamageInBiome(biome) && !TileTotem.isInsideVampireAreaCached(this.vampire.func_130014_f_().field_73011_w.getDimension(), this.vampire.func_180425_c()));
        }
        return this.cache && this.vampire.func_130014_f_().func_72935_r() && !this.vampire.isIgnoringSundamage();
    }
    
    public void func_75249_e() {
        ((PathNavigateGround)this.vampire.func_70661_as()).func_179685_e(true);
    }
}
