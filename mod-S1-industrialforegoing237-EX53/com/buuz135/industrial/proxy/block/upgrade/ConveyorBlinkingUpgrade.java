// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.block.upgrade;

import net.minecraft.world.World;
import javax.annotation.Nonnull;
import java.util.Collections;
import java.util.Set;
import net.minecraft.util.text.TextFormatting;
import com.buuz135.industrial.gui.component.TextGuiComponent;
import com.buuz135.industrial.gui.component.TextureGuiComponent;
import com.buuz135.industrial.gui.component.TexturedStateButtonGuiComponent;
import com.buuz135.industrial.gui.component.StateButtonInfo;
import net.minecraft.util.ResourceLocation;
import com.buuz135.industrial.proxy.block.filter.IFilter;
import com.buuz135.industrial.gui.component.FilterGuiComponent;
import com.buuz135.industrial.api.conveyor.gui.IGuiComponent;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.properties.IProperty;
import com.buuz135.industrial.proxy.block.BlockConveyor;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumFacing;
import com.buuz135.industrial.api.conveyor.ConveyorUpgradeFactory;
import com.buuz135.industrial.api.conveyor.IConveyorContainer;
import com.buuz135.industrial.proxy.block.filter.ItemStackFilter;
import com.buuz135.industrial.proxy.block.Cuboid;
import com.buuz135.industrial.api.conveyor.ConveyorUpgrade;

public class ConveyorBlinkingUpgrade extends ConveyorUpgrade
{
    public static Cuboid BB;
    private ItemStackFilter filter;
    private boolean whitelist;
    private int verticalDisplacement;
    private int horizontalDisplacement;
    
    public ConveyorBlinkingUpgrade(final IConveyorContainer container, final ConveyorUpgradeFactory factory, final EnumFacing side) {
        super(container, factory, side);
        this.filter = new ItemStackFilter(20, 20, 3, 3);
        this.whitelist = false;
        this.verticalDisplacement = 0;
        this.horizontalDisplacement = 1;
    }
    
    @Override
    public void handleEntity(final Entity entity) {
        super.handleEntity(entity);
        if (this.whitelist != this.filter.matches(entity)) {
            return;
        }
        final EnumFacing direction = (EnumFacing)this.getContainer().getConveyorWorld().func_180495_p(this.getContainer().getConveyorPosition()).func_177229_b((IProperty)BlockConveyor.FACING);
        final Vec3d vec3d = new Vec3d((double)(this.horizontalDisplacement * direction.func_176730_m().func_177958_n()), (double)this.verticalDisplacement, (double)(this.horizontalDisplacement * direction.func_176730_m().func_177952_p()));
        final BlockPos pos = this.getPos().func_177963_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
        entity.func_70107_b(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.25, pos.func_177952_p() + 0.5);
        this.getWorld().func_184148_a((EntityPlayer)null, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, SoundEvents.field_187544_ad, SoundCategory.AMBIENT, 0.5f, 1.0f);
    }
    
    @Override
    public Cuboid getBoundingBox() {
        return ConveyorBlinkingUpgrade.BB;
    }
    
    @Override
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound compound = (super.serializeNBT() == null) ? new NBTTagCompound() : super.serializeNBT();
        compound.func_74782_a("Filter", (NBTBase)this.filter.serializeNBT());
        compound.func_74757_a("Whitelist", this.whitelist);
        compound.func_74780_a("VerticalDisplacement", (double)this.verticalDisplacement);
        compound.func_74780_a("HorizontalDisplacement", (double)this.horizontalDisplacement);
        return compound;
    }
    
    @Override
    public void deserializeNBT(final NBTTagCompound nbt) {
        super.deserializeNBT(nbt);
        if (nbt.func_74764_b("Filter")) {
            this.filter.deserializeNBT(nbt.func_74775_l("Filter"));
        }
        this.whitelist = nbt.func_74767_n("Whitelist");
        this.horizontalDisplacement = nbt.func_74762_e("HorizontalDisplacement");
        this.verticalDisplacement = nbt.func_74762_e("VerticalDisplacement");
    }
    
    @Override
    public boolean hasGui() {
        return true;
    }
    
    @Override
    public void handleButtonInteraction(final int buttonId, final NBTTagCompound compound) {
        super.handleButtonInteraction(buttonId, compound);
        if (buttonId >= 0 && buttonId < this.filter.getFilter().length) {
            this.filter.setFilter(buttonId, new ItemStack(compound));
            this.getContainer().requestSync();
        }
        if (buttonId == 10) {
            this.whitelist = !this.whitelist;
            this.getContainer().requestSync();
        }
        if (buttonId == 11 && this.horizontalDisplacement < 8) {
            ++this.horizontalDisplacement;
            this.getContainer().requestSync();
        }
        if (buttonId == 12 && this.horizontalDisplacement > 1) {
            --this.horizontalDisplacement;
            this.getContainer().requestSync();
        }
        if (buttonId == 13 && this.verticalDisplacement < 8) {
            ++this.verticalDisplacement;
            this.getContainer().requestSync();
        }
        if (buttonId == 14 && this.verticalDisplacement > -8) {
            --this.verticalDisplacement;
            this.getContainer().requestSync();
        }
    }
    
    @Override
    public void addComponentsToGui(final List<IGuiComponent> componentList) {
        super.addComponentsToGui(componentList);
        componentList.add(new FilterGuiComponent(this.filter.getLocX(), this.filter.getLocY(), this.filter.getSizeX(), this.filter.getSizeY()) {
            @Override
            public IFilter getFilter() {
                return ConveyorBlinkingUpgrade.this.filter;
            }
        });
        final ResourceLocation res = new ResourceLocation("industrialforegoing", "textures/gui/machines.png");
        componentList.add(new TexturedStateButtonGuiComponent(10, 80, 19, 18, 18, new StateButtonInfo[] { new StateButtonInfo(0, res, 1, 214, new String[] { "whitelist" }), new StateButtonInfo(1, res, 20, 214, new String[] { "blacklist" }) }) {
            @Override
            public int getState() {
                return ConveyorBlinkingUpgrade.this.whitelist ? 0 : 1;
            }
        });
        componentList.add(new TextureGuiComponent(80, 40, 16, 16, res, 2, 234, new String[] { "distance_horizontal" }));
        componentList.add(new TextureGuiComponent(80, 56, 16, 16, res, 21, 234, new String[] { "distance_vertical" }));
        componentList.add(new TextGuiComponent(104, 44) {
            @Override
            public String getText() {
                return TextFormatting.DARK_GRAY + " " + ConveyorBlinkingUpgrade.this.horizontalDisplacement;
            }
        });
        componentList.add(new TextGuiComponent(104, 61) {
            @Override
            public String getText() {
                return TextFormatting.DARK_GRAY + ((ConveyorBlinkingUpgrade.this.verticalDisplacement >= 0) ? " " : "") + ConveyorBlinkingUpgrade.this.verticalDisplacement;
            }
        });
        componentList.add(new TexturedStateButtonGuiComponent(11, 130, 40, 14, 14, new StateButtonInfo[] { new StateButtonInfo(0, res, 1, 104, new String[] { "increase" }) }) {
            @Override
            public int getState() {
                return 0;
            }
        });
        componentList.add(new TexturedStateButtonGuiComponent(12, 146, 40, 14, 14, new StateButtonInfo[] { new StateButtonInfo(0, res, 16, 104, new String[] { "decrease" }) }) {
            @Override
            public int getState() {
                return 0;
            }
        });
        componentList.add(new TexturedStateButtonGuiComponent(13, 130, 56, 14, 14, new StateButtonInfo[] { new StateButtonInfo(0, res, 1, 104, new String[] { "increase" }) }) {
            @Override
            public int getState() {
                return 0;
            }
        });
        componentList.add(new TexturedStateButtonGuiComponent(14, 146, 56, 14, 14, new StateButtonInfo[] { new StateButtonInfo(0, res, 16, 104, new String[] { "decrease" }) }) {
            @Override
            public int getState() {
                return 0;
            }
        });
    }
    
    static {
        ConveyorBlinkingUpgrade.BB = new Cuboid(0.1875, 0.0625, 0.1875, 0.8125, 0.075, 0.8125, EnumFacing.DOWN.func_176745_a(), false);
    }
    
    public static class Factory extends ConveyorUpgradeFactory
    {
        public Factory() {
            this.setRegistryName("blinking");
        }
        
        @Override
        public ConveyorUpgrade create(final IConveyorContainer container, final EnumFacing face) {
            return new ConveyorBlinkingUpgrade(container, this, face);
        }
        
        @Override
        public Set<ResourceLocation> getTextures() {
            return Collections.singleton(new ResourceLocation("industrialforegoing", "blocks/conveyor_blinking_upgrade"));
        }
        
        @Nonnull
        @Override
        public Set<EnumFacing> getValidFacings() {
            return (Set<EnumFacing>)Factory.DOWN;
        }
        
        @Override
        public EnumFacing getSideForPlacement(final World world, final BlockPos pos, final EntityPlayer player) {
            return EnumFacing.DOWN;
        }
        
        @Nonnull
        @Override
        public ResourceLocation getModel(final EnumFacing upgradeSide, final EnumFacing conveyorFacing) {
            return new ResourceLocation("industrialforegoing", "block/conveyor_upgrade_blinking");
        }
        
        @Nonnull
        @Override
        public ResourceLocation getItemModel() {
            return new ResourceLocation("industrialforegoing", "conveyor_blinking_upgrade");
        }
    }
}
