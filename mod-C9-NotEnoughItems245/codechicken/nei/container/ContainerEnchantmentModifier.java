// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.container;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import codechicken.lib.texture.TextureUtils;
import java.util.Iterator;
import net.minecraft.item.Item;
import codechicken.nei.util.NEIServerUtils;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.inventory.Slot;
import net.minecraft.util.ResourceLocation;
import codechicken.nei.network.NEIClientPacketHandler;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.InventoryPlayer;
import codechicken.nei.gui.GuiEnchantmentModifier;
import java.util.ArrayList;
import net.minecraft.inventory.ContainerEnchantment;

public class ContainerEnchantmentModifier extends ContainerEnchantment
{
    public ArrayList<EnchantmentHash> slotEnchantment;
    public int level;
    public int scrollclicky;
    public float scrollpercent;
    public int scrollmousey;
    public float percentscrolled;
    public int relx;
    public int rely;
    public int height;
    public int cwidth;
    public int slotheight;
    public GuiEnchantmentModifier parentscreen;
    
    public ContainerEnchantmentModifier(final InventoryPlayer inventoryplayer, final World world) {
        super(inventoryplayer, world, new BlockPos(0, 0, 0));
        this.slotEnchantment = new ArrayList<EnchantmentHash>();
        this.level = 5;
        this.scrollclicky = -1;
        this.relx = 60;
        this.rely = 14;
        this.height = 57;
        this.cwidth = 101;
        this.slotheight = 19;
    }
    
    public int getNumSlots() {
        return this.slotEnchantment.size();
    }
    
    public int getScrollBarHeight() {
        final int sbarh = (int)(this.height / (float)this.getContentHeight() * this.height);
        if (sbarh > this.height) {
            return this.height;
        }
        if (sbarh < this.height / 15) {
            return this.height / 15;
        }
        return sbarh;
    }
    
    public int getScrollBarWidth() {
        return 7;
    }
    
    public int getContentHeight() {
        return this.slotheight * this.getNumSlots();
    }
    
    public int getScrolledSlots() {
        final int slots = this.getNumSlots();
        final int shownslots = this.height / this.slotheight;
        return (int)(this.percentscrolled * (slots - shownslots) + 0.5f);
    }
    
    private int getClickedSlot(final int mousey) {
        return (mousey - this.rely) / this.slotheight + this.getScrolledSlots();
    }
    
    public void calculatePercentScrolled() {
        final int barempty = this.height - this.getScrollBarHeight();
        if (this.scrollclicky >= 0) {
            final int scrolldiff = this.scrollmousey - this.scrollclicky;
            this.percentscrolled = scrolldiff / (float)barempty + this.scrollpercent;
        }
        if (this.percentscrolled < 0.0f) {
            this.percentscrolled = 0.0f;
        }
        if (this.percentscrolled > 1.0f) {
            this.percentscrolled = 1.0f;
        }
        final int sbary = this.rely + (int)(barempty * this.percentscrolled + 0.5);
        this.percentscrolled = (sbary - this.rely) / (float)barempty;
    }
    
    public boolean clickScrollBar(int mousex, int mousey, final int button) {
        mousex -= this.parentscreen.getGuiLeft();
        mousey -= this.parentscreen.getGuiTop();
        final int barempty = this.height - this.getScrollBarHeight();
        final int sbary = this.rely + (int)(barempty * this.percentscrolled + 0.5);
        if (button == 0 && this.getScrollBarHeight() < this.height && mousex >= this.relx + this.cwidth && mousex < this.relx + this.cwidth + this.getScrollBarWidth() && mousey >= this.rely && mousey < this.rely + this.height) {
            if (mousey < sbary) {
                this.percentscrolled = (mousey - this.rely) / (float)barempty;
                this.calculatePercentScrolled();
            }
            else if (mousey > sbary + this.getScrollBarHeight()) {
                this.percentscrolled = (mousey - this.rely - this.getScrollBarHeight() + 1) / (float)barempty;
                this.calculatePercentScrolled();
            }
            else {
                this.scrollclicky = mousey;
                this.scrollpercent = this.percentscrolled;
                this.scrollmousey = mousey;
            }
            return true;
        }
        return false;
    }
    
    public void mouseUp(final int mousex, final int mousey, final int button) {
        if (this.scrollclicky >= 0 && button == 0) {
            this.scrollclicky = -1;
        }
    }
    
    public boolean clickButton(int mousex, int mousey, final int button) {
        mousex -= this.parentscreen.getGuiLeft();
        mousey -= this.parentscreen.getGuiTop();
        if (mousex < this.relx || mousex >= this.relx + this.cwidth || mousey < this.rely || mousey > this.rely + this.height) {
            return false;
        }
        final int slot = this.getClickedSlot(mousey);
        if (slot >= this.getNumSlots()) {
            return false;
        }
        this.toggleSlotEnchantment(slot);
        return true;
    }
    
    private void toggleSlotEnchantment(final int slot) {
        final EnchantmentHash e = this.slotEnchantment.get(slot);
        if (e.state == 2) {
            NEIClientPacketHandler.sendModifyEnchantment(Enchantment.func_185258_b(e.enchantment), 0, false);
            e.state = 0;
        }
        else {
            if (e.state == 1) {
                return;
            }
            NEIClientPacketHandler.sendModifyEnchantment(Enchantment.func_185258_b(e.enchantment), this.level, true);
            e.state = 2;
        }
        this.updateEnchantmentOptions(GuiEnchantmentModifier.validateEnchantments());
    }
    
    @Deprecated
    public boolean addEnchantment(final int e, final int level) {
        return this.addEnchantment(((ResourceLocation)Enchantment.field_185264_b.func_177774_c((Object)Enchantment.func_185262_c(e))).toString(), level);
    }
    
    public boolean addEnchantment(final String enchantmentLocation, final int level) {
        final Enchantment enchantment = Enchantment.func_180305_b(enchantmentLocation);
        if (enchantment != null) {
            this.field_75151_b.get(0).func_75211_c().func_77966_a(enchantment, level);
            return true;
        }
        return false;
    }
    
    @Deprecated
    public void removeEnchantment(final int e) {
        final ItemStack stack = this.field_75151_b.get(0).func_75211_c();
        final NBTTagList nbttaglist = stack.func_77986_q();
        if (nbttaglist != null) {
            for (int i = 0; i < nbttaglist.func_74745_c(); ++i) {
                final int ID = nbttaglist.func_150305_b(i).func_74765_d("id");
                if (ID == e) {
                    nbttaglist.func_74744_a(i);
                    if (nbttaglist.func_74745_c() == 0) {
                        stack.func_77978_p().func_82580_o("ench");
                    }
                    if (stack.func_77978_p().func_82582_d()) {
                        stack.func_77982_d((NBTTagCompound)null);
                    }
                    return;
                }
            }
        }
    }
    
    public boolean func_75145_c(final EntityPlayer entityplayer) {
        return true;
    }
    
    public void func_75130_a(final IInventory iinventory) {
        if (this.parentscreen != null) {
            this.updateEnchantmentOptions(GuiEnchantmentModifier.validateEnchantments());
        }
    }
    
    public void updateEnchantmentOptions(final boolean validate) {
        final int numoptions = this.slotEnchantment.size();
        this.slotEnchantment.clear();
        final ItemStack toolstack = this.func_75139_a(0).func_75211_c();
        if (toolstack.func_190926_b()) {
            this.percentscrolled = 0.0f;
            return;
        }
        final Item item = toolstack.func_77973_b();
        final int enchantablity = item.getItemEnchantability(toolstack);
        if (enchantablity == 0 && validate) {
            this.percentscrolled = 0.0f;
            return;
        }
        for (final Enchantment enchantment : Enchantment.field_185264_b) {
            if (enchantment != null && enchantment.field_77351_y != null) {
                if (!enchantment.field_77351_y.func_77557_a(item) && validate) {
                    continue;
                }
                int state = 0;
                int level = -1;
                if (NEIServerUtils.stackHasEnchantment(toolstack, Enchantment.func_185258_b(enchantment))) {
                    state = 2;
                    level = NEIServerUtils.getEnchantmentLevel(toolstack, Enchantment.func_185258_b(enchantment));
                }
                else if (NEIServerUtils.doesEnchantmentConflict(NEIServerUtils.getEnchantments(toolstack), enchantment) && validate) {
                    state = 1;
                }
                this.slotEnchantment.add(new EnchantmentHash(enchantment, state, level));
            }
        }
        if (numoptions != this.slotEnchantment.size()) {
            this.percentscrolled = 0.0f;
        }
    }
    
    public void drawSlots(final GuiEnchantmentModifier gui) {
        for (int slot = 0; slot < 3; ++slot) {
            int shade = 0;
            String text = "";
            final int containerslot = slot + this.getScrolledSlots();
            if (containerslot + 1 > this.slotEnchantment.size()) {
                shade = 1;
            }
            else {
                final EnchantmentHash e = this.slotEnchantment.get(containerslot);
                shade = e.state;
                text = e.enchantment.func_77316_c((e.level == -1) ? this.level : e.level);
                if (gui.field_146297_k.field_71466_p.func_78256_a(text) > 95 && text.contains("Projectile")) {
                    text = text.replace("Projectile", "Proj");
                }
                if (gui.field_146297_k.field_71466_p.func_78256_a(text) > 95 && text.contains("Protection")) {
                    text = text.replace("Protection", "Protect");
                }
                if (gui.field_146297_k.field_71466_p.func_78256_a(text) > 95 && text.contains("Bane of")) {
                    text = text.replace("Bane of ", "");
                }
            }
            TextureUtils.changeTexture("textures/gui/container/enchanting_table.png");
            GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
            if (this.hasScrollBar()) {
                gui.func_73729_b(this.relx, this.rely + slot * this.slotheight, 0, gui.getYSize() + this.slotheight * shade, this.cwidth - 30, this.slotheight);
                gui.func_73729_b(this.relx + this.cwidth - 30, this.rely + slot * this.slotheight, this.cwidth - 23, gui.getYSize() + this.slotheight * shade, 30, this.slotheight);
            }
            else {
                gui.func_73729_b(this.relx, this.rely + slot * this.slotheight, 0, gui.getYSize() + this.slotheight * shade, this.cwidth + 7, this.slotheight);
            }
            gui.getFontRenderer().func_78276_b(text, this.relx + 4, this.rely + slot * this.slotheight + 5, this.textColourFromState(shade));
        }
    }
    
    private boolean hasScrollBar() {
        return this.getNumSlots() > 3;
    }
    
    public void drawScrollBar(final GuiEnchantmentModifier gui) {
        if (!this.hasScrollBar()) {
            return;
        }
        final int sbary = this.rely + (int)((this.height - this.getScrollBarHeight()) * this.percentscrolled + 0.5);
        final int sbarx = this.relx + this.cwidth;
        Gui.func_73734_a(sbarx, this.rely, sbarx + this.getScrollBarWidth(), this.rely + this.height, -14671840);
        Gui.func_73734_a(sbarx, sbary, sbarx + this.getScrollBarWidth(), sbary + this.getScrollBarHeight(), -7631989);
        Gui.func_73734_a(sbarx, sbary, sbarx + this.getScrollBarWidth() - 1, sbary + this.getScrollBarHeight() - 1, -986896);
        Gui.func_73734_a(sbarx + 1, sbary + 1, sbarx + this.getScrollBarWidth() - 1, sbary + this.getScrollBarHeight() - 1, -11184811);
        Gui.func_73734_a(sbarx + 1, sbary + 1, sbarx + this.getScrollBarWidth() - 2, sbary + this.getScrollBarHeight() - 2, -3750202);
    }
    
    private int textColourFromState(final int shade) {
        switch (shade) {
            case 0: {
                return 6839882;
            }
            case 1: {
                return 4226832;
            }
            default: {
                return 16777088;
            }
        }
    }
    
    public void onUpdate(final int mousex, final int mousey) {
        this.processScrollMouse(mousey);
    }
    
    public void processScrollMouse(int mousey) {
        mousey -= this.parentscreen.getGuiTop();
        if (this.scrollclicky >= 0) {
            final int scrolldiff = mousey - this.scrollclicky;
            final int barupallowed = (int)((this.height - this.getScrollBarHeight()) * this.scrollpercent + 0.5);
            final int bardownallowed = this.height - this.getScrollBarHeight() - barupallowed;
            if (-scrolldiff > barupallowed) {
                this.scrollmousey = this.scrollclicky - barupallowed;
            }
            else if (scrolldiff > bardownallowed) {
                this.scrollmousey = this.scrollclicky + bardownallowed;
            }
            else {
                this.scrollmousey = mousey;
            }
            this.calculatePercentScrolled();
        }
    }
    
    public static class EnchantmentHash
    {
        Enchantment enchantment;
        int state;
        int level;
        
        public EnchantmentHash(final Enchantment e, final int i, final int l) {
            this.enchantment = e;
            this.state = i;
            this.level = l;
        }
    }
}
