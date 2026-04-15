// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.select;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.SoundCategory;
import noppes.npcs.client.controllers.MusicController;
import net.minecraft.client.gui.GuiButton;
import com.google.common.collect.Lists;
import net.minecraft.client.gui.GuiScreen;
import noppes.npcs.client.gui.util.GuiNpcButton;
import java.util.Iterator;
import java.util.Set;
import java.util.ArrayList;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.audio.SoundRegistry;
import net.minecraft.client.Minecraft;
import java.util.List;
import java.util.HashMap;
import net.minecraft.util.ResourceLocation;
import noppes.npcs.client.gui.util.GuiCustomScroll;
import noppes.npcs.client.gui.util.ICustomScrollListener;
import noppes.npcs.client.gui.util.SubGuiInterface;

public class GuiSoundSelection extends SubGuiInterface implements ICustomScrollListener
{
    private GuiCustomScroll scrollCategories;
    private GuiCustomScroll scrollQuests;
    private String selectedDomain;
    public ResourceLocation selectedResource;
    private HashMap<String, List<String>> domains;
    
    public GuiSoundSelection(final String sound) {
        this.domains = new HashMap<String, List<String>>();
        this.drawDefaultBackground = false;
        this.title = "";
        this.setBackground("menubg.png");
        this.xSize = 366;
        this.ySize = 226;
        final SoundHandler handler = Minecraft.func_71410_x().func_147118_V();
        final SoundRegistry registry = (SoundRegistry)ObfuscationReflectionHelper.getPrivateValue((Class)SoundHandler.class, (Object)handler, 4);
        final Set<ResourceLocation> set = registry.func_148742_b();
        for (final ResourceLocation location : set) {
            List<String> list = this.domains.get(location.func_110624_b());
            if (list == null) {
                this.domains.put(location.func_110624_b(), list = new ArrayList<String>());
            }
            list.add(location.func_110623_a());
            this.domains.put(location.func_110624_b(), list);
        }
        if (sound != null && !sound.isEmpty()) {
            this.selectedResource = new ResourceLocation(sound);
            this.selectedDomain = this.selectedResource.func_110624_b();
            if (!this.domains.containsKey(this.selectedDomain)) {
                this.selectedDomain = null;
            }
        }
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.addButton(new GuiNpcButton(2, this.guiLeft + this.xSize - 26, this.guiTop + 4, 20, 20, "X"));
        this.addButton(new GuiNpcButton(1, this.guiLeft + 160, this.guiTop + 212, 70, 20, "gui.play", this.selectedResource != null));
        if (this.scrollCategories == null) {
            (this.scrollCategories = new GuiCustomScroll(this, 0)).setSize(90, 200);
        }
        this.scrollCategories.setList(Lists.newArrayList((Iterable)this.domains.keySet()));
        if (this.selectedDomain != null) {
            this.scrollCategories.setSelected(this.selectedDomain);
        }
        this.scrollCategories.guiLeft = this.guiLeft + 4;
        this.scrollCategories.guiTop = this.guiTop + 14;
        this.addScroll(this.scrollCategories);
        if (this.scrollQuests == null) {
            (this.scrollQuests = new GuiCustomScroll(this, 1)).setSize(250, 200);
        }
        if (this.selectedDomain != null) {
            this.scrollQuests.setList(this.domains.get(this.selectedDomain));
        }
        if (this.selectedResource != null) {
            this.scrollQuests.setSelected(this.selectedResource.func_110623_a());
        }
        this.scrollQuests.guiLeft = this.guiLeft + 95;
        this.scrollQuests.guiTop = this.guiTop + 14;
        this.addScroll(this.scrollQuests);
    }
    
    @Override
    protected void func_146284_a(final GuiButton guibutton) {
        super.func_146284_a(guibutton);
        if (guibutton.field_146127_k == 1) {
            MusicController.Instance.stopMusic();
            final BlockPos pos = this.player.func_180425_c();
            MusicController.Instance.playSound(SoundCategory.NEUTRAL, this.selectedResource.toString(), pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), 1.0f, 1.0f);
        }
        if (guibutton.field_146127_k == 2) {
            this.close();
        }
    }
    
    @Override
    public void scrollClicked(final int i, final int j, final int k, final GuiCustomScroll scroll) {
        if (scroll.id == 0) {
            this.selectedDomain = scroll.getSelected();
            this.selectedResource = null;
            this.scrollQuests.selected = -1;
        }
        if (scroll.id == 1) {
            this.selectedResource = new ResourceLocation(this.selectedDomain, scroll.getSelected());
        }
        this.func_73866_w_();
    }
    
    @Override
    public void scrollDoubleClicked(final String selection, final GuiCustomScroll scroll) {
        if (this.selectedResource == null) {
            return;
        }
        this.close();
    }
}
