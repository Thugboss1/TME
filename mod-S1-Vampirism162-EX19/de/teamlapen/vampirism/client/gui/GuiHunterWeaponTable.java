// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.gui;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.block.properties.IProperty;
import de.teamlapen.vampirism.blocks.BlockWeaponTable;
import net.minecraft.inventory.Container;
import de.teamlapen.vampirism.inventory.HunterWeaponTableContainer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiContainer;

@SideOnly(Side.CLIENT)
public class GuiHunterWeaponTable extends GuiContainer
{
    private static final ResourceLocation TABLE_GUI_TEXTURES;
    private static final ResourceLocation TABLE_GUI_TEXTURES_LAVA;
    private static final ResourceLocation TABLE_GUI_TEXTURES_MISSING_LAVA;
    private final BlockPos pos;
    private final World world;
    private int lava;
    private boolean isMissingLava;
    
    public GuiHunterWeaponTable(final InventoryPlayer inventoryPlayer, final World world, final BlockPos pos) {
        super((Container)new HunterWeaponTableContainer(inventoryPlayer, world, pos));
        this.lava = 0;
        this.isMissingLava = false;
        this.field_146999_f = 196;
        this.field_147000_g = 191;
        this.pos = pos;
        this.world = world;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        final IBlockState blockState = this.world.func_180495_p(this.pos);
        if (blockState.func_177230_c() instanceof BlockWeaponTable) {
            this.lava = (int)blockState.func_177229_b((IProperty)BlockWeaponTable.LAVA);
            if (this.world.func_82737_E() % 10L == 4L) {
                this.isMissingLava = ((HunterWeaponTableContainer)this.field_147002_h).isMissingLava();
            }
        }
        else {
            this.field_146297_k.func_147108_a((GuiScreen)null);
            this.field_146297_k.func_71381_h();
        }
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final int i = (this.field_146294_l - this.field_146999_f) / 2;
        final int j = (this.field_146295_m - this.field_147000_g) / 2;
        this.field_146297_k.func_110434_K().func_110577_a(GuiHunterWeaponTable.TABLE_GUI_TEXTURES);
        this.func_73729_b(i, j, 0, 0, this.field_146999_f, this.field_147000_g);
        if (this.lava > 0) {
            this.field_146297_k.func_110434_K().func_110577_a(GuiHunterWeaponTable.TABLE_GUI_TEXTURES_LAVA);
            this.func_73729_b(i, j, 0, 0, this.field_146999_f, this.field_147000_g);
        }
        if (this.isMissingLava) {
            this.field_146297_k.func_110434_K().func_110577_a(GuiHunterWeaponTable.TABLE_GUI_TEXTURES_MISSING_LAVA);
            this.func_73729_b(i, j, 0, 0, this.field_146999_f, this.field_147000_g);
        }
    }
    
    static {
        TABLE_GUI_TEXTURES = new ResourceLocation("vampirism", "textures/gui/weapon_table.png");
        TABLE_GUI_TEXTURES_LAVA = new ResourceLocation("vampirism", "textures/gui/weapon_table_lava.png");
        TABLE_GUI_TEXTURES_MISSING_LAVA = new ResourceLocation("vampirism", "textures/gui/weapon_table_missing_lava.png");
    }
}
