// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.player.skills;

import java.util.Collection;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism.api.entity.player.actions.IAction;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;

public class ActionSkill<T extends IFactionPlayer> extends VampirismSkill<T>
{
    private static final ResourceLocation defaultIcons;
    private final IAction action;
    private final boolean customDescription;
    
    @Deprecated
    public ActionSkill(final String id, final IAction action) {
        this(new ResourceLocation("vampirism", id), action, false);
    }
    
    @Deprecated
    public ActionSkill(final String id, final IAction action, final boolean customDescription) {
        this(new ResourceLocation("vampirism", id), action, customDescription);
    }
    
    public ActionSkill(final ResourceLocation id, final IAction action) {
        this(id, action, false);
    }
    
    public ActionSkill(final ResourceLocation id, final IAction action, final boolean customDescription) {
        super(action.getFaction());
        this.action = action;
        this.setRegistryName(id);
        this.customDescription = customDescription;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public ResourceLocation getIconLoc() {
        return (this.action.getIconLoc() == null) ? ActionSkill.defaultIcons : this.action.getIconLoc();
    }
    
    @Override
    public String getLocalizedDescription() {
        return UtilLib.translate(this.customDescription ? ("text.vampirism.skill." + this.getRegistryName().func_110623_a() + ".desc") : "text.vampirism.skill.unlocks_action");
    }
    
    @SideOnly(Side.CLIENT)
    public int getMinU() {
        return this.action.getMinU();
    }
    
    @SideOnly(Side.CLIENT)
    public int getMinV() {
        return this.action.getMinV();
    }
    
    @Override
    public String getUnlocalizedName() {
        return this.action.getUnlocalizedName();
    }
    
    @Override
    protected void getActions(final Collection<IAction> list) {
        list.add(this.action);
    }
    
    static {
        defaultIcons = new ResourceLocation("vampirism", "textures/gui/actions.png");
    }
}
