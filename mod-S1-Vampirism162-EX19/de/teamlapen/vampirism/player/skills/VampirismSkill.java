// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.player.skills;

import de.teamlapen.vampirism.api.entity.player.vampire.IVampirePlayer;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.api.entity.player.hunter.IHunterPlayer;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import de.teamlapen.vampirism.api.entity.player.skills.DefaultSkill;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;

public abstract class VampirismSkill<T extends IFactionPlayer> extends DefaultSkill<T>
{
    private String description;
    
    public VampirismSkill(final IPlayableFaction<T> faction) {
        super(faction);
        this.description = null;
    }
    
    @SideOnly(Side.CLIENT)
    public ResourceLocation getIconLoc() {
        return null;
    }
    
    public String getLocalizedDescription() {
        return (this.description == null) ? null : UtilLib.translate(this.description);
    }
    
    public String getUnlocalizedName() {
        return "text.vampirism.skill." + this.getRegistryName().func_110623_a();
    }
    
    public void setHasDefaultDescription() {
        this.description = "text.vampirism.skill." + this.getRegistryName().func_110623_a() + ".desc";
    }
    
    public static class SimpleHunterSkill extends VampirismSkill<IHunterPlayer>
    {
        private final int u;
        private final int v;
        
        public SimpleHunterSkill(final ResourceLocation id, final int u, final int v, final boolean desc) {
            super(VReference.HUNTER_FACTION);
            this.setRegistryName(id);
            this.u = u;
            this.v = v;
            if (desc) {
                this.setHasDefaultDescription();
            }
        }
        
        @Deprecated
        public SimpleHunterSkill(final String id, final int u, final int v, final boolean desc) {
            this(new ResourceLocation("vampirism", id), u, v, desc);
        }
        
        public int getMinU() {
            return this.u;
        }
        
        public int getMinV() {
            return this.v;
        }
    }
    
    public static class SimpleVampireSkill extends VampirismSkill<IVampirePlayer>
    {
        private final int u;
        private final int v;
        
        @Deprecated
        public SimpleVampireSkill(final String id, final int u, final int v, final boolean desc) {
            this(new ResourceLocation("vampirism", id), u, v, desc);
        }
        
        public SimpleVampireSkill(final ResourceLocation id, final int u, final int v, final boolean desc) {
            super(VReference.VAMPIRE_FACTION);
            this.setRegistryName(id);
            this.u = u;
            this.v = v;
            if (desc) {
                this.setHasDefaultDescription();
            }
        }
        
        public int getMinU() {
            return this.u;
        }
        
        public int getMinV() {
            return this.v;
        }
    }
}
