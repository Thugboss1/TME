// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.stack;

import net.minecraft.block.state.IBlockState;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import net.minecraftforge.oredict.OreDictionary;
import com.creativemd.creativecore.common.gui.controls.gui.GuiComboBox;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import com.creativemd.creativecore.common.gui.GuiControl;
import com.creativemd.creativecore.common.gui.controls.gui.GuiStateButton;
import com.creativemd.creativecore.common.gui.controls.gui.GuiLabel;
import com.creativemd.creativecore.common.gui.controls.gui.GuiTextfield;
import net.minecraft.entity.player.EntityPlayer;
import com.creativemd.creativecore.common.gui.controls.gui.custom.GuiStackSelectorAll;
import com.creativemd.creativecore.common.gui.event.gui.GuiControlChangedEvent;
import com.creativemd.creativecore.common.config.gui.SubGuiFullItemDialog;
import java.util.Iterator;
import java.util.Set;
import java.util.LinkedHashMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public abstract class GuiInfoHandler
{
    private static LinkedHashMap<String, GuiInfoHandler> handlers;
    public static GuiInfoHandler defaultHandler;
    private String name;
    
    public static void registerGuiInfoHandler(final String name, final GuiInfoHandler handler) {
        handler.name = name;
        GuiInfoHandler.handlers.put(name, handler);
    }
    
    public static Set<String> getNames() {
        return GuiInfoHandler.handlers.keySet();
    }
    
    public static GuiInfoHandler getHandler(final InfoStack info) {
        if (info != null) {
            for (final GuiInfoHandler handler : GuiInfoHandler.handlers.values()) {
                if (handler.canHandle(info)) {
                    return handler;
                }
            }
        }
        return GuiInfoHandler.defaultHandler;
    }
    
    public static GuiInfoHandler getHandler(final String name) {
        final GuiInfoHandler handler = GuiInfoHandler.handlers.get(name);
        if (handler == null) {
            return GuiInfoHandler.defaultHandler;
        }
        return handler;
    }
    
    public String getName() {
        return this.name;
    }
    
    public abstract boolean canHandle(final InfoStack p0);
    
    public abstract void createControls(final SubGuiFullItemDialog p0, final InfoStack p1);
    
    public abstract InfoStack parseInfo(final SubGuiFullItemDialog p0, final int p1);
    
    public void onChanged(final SubGuiFullItemDialog gui, final GuiControlChangedEvent event) {
    }
    
    static {
        GuiInfoHandler.handlers = new LinkedHashMap<String, GuiInfoHandler>();
        registerGuiInfoHandler("Default", GuiInfoHandler.defaultHandler = new GuiInfoHandler() {
            @Override
            public void createControls(final SubGuiFullItemDialog gui, final InfoStack info) {
                final GuiStackSelectorAll selector = new GuiStackSelectorAll("inv", 0, 30, 122, null, new GuiStackSelectorAll.CreativeCollector(new GuiStackSelectorAll.SearchSelector()));
                gui.controls.add(selector);
                gui.controls.add(new GuiTextfield("search", "", 0, 57, 144, 14));
                gui.controls.add(new GuiLabel("guilabel1", 0, 80));
                gui.controls.add(new GuiLabel("guilabel2", 0, 90));
                final GuiStateButton damage = new GuiStateButton("damage", 0, 0, 106, 70, 14, new String[] { "Damage: Off", "Damage: On" });
                gui.controls.add(damage);
                final GuiStateButton nbt = new GuiStateButton("nbt", 0, 80, 106, 60, 14, new String[] { "NBT: Off", "NBT: On" });
                gui.controls.add(nbt);
                if (info instanceof InfoBlock || info instanceof InfoItem || info instanceof InfoItemStack) {
                    selector.setSelectedForce(info.getItemStack().func_77946_l());
                    if (info instanceof InfoItemStack) {
                        damage.nextState();
                        if (((InfoItemStack)info).needNBT) {
                            nbt.nextState();
                        }
                    }
                }
                this.onChanged(gui, new GuiControlChangedEvent(selector));
            }
            
            @Override
            public boolean canHandle(final InfoStack info) {
                return info instanceof InfoBlock || info instanceof InfoItem || info instanceof InfoItemStack;
            }
            
            @Override
            public InfoStack parseInfo(final SubGuiFullItemDialog gui, final int stackSize) {
                final ItemStack stack = ((GuiStackSelectorAll)gui.get("inv")).getSelected();
                if (stack == null) {
                    return null;
                }
                final boolean damage = ((GuiStateButton)gui.get("damage")).getState() == 1;
                final boolean nbt = ((GuiStateButton)gui.get("nbt")).getState() == 1;
                if (damage) {
                    return new InfoItemStack(stack.func_77946_l(), nbt, stackSize);
                }
                if (!(Block.func_149634_a(stack.func_77973_b()) instanceof BlockAir)) {
                    return new InfoBlock(Block.func_149634_a(stack.func_77973_b()), stackSize);
                }
                return new InfoItem(stack.func_77973_b(), stackSize);
            }
            
            @Override
            public void onChanged(final SubGuiFullItemDialog gui, final GuiControlChangedEvent event) {
                if (event.source.is("search")) {
                    final GuiStackSelectorAll inv = (GuiStackSelectorAll)gui.get("inv");
                    ((GuiStackSelectorAll.SearchSelector)inv.collector.selector).search = ((GuiTextfield)event.source).text.toLowerCase();
                    inv.updateCollectedStacks();
                    inv.closeBox();
                }
                else if (event.source.is("inv")) {
                    final GuiStackSelectorAll selector = (GuiStackSelectorAll)gui.get("inv");
                    if (selector != null) {
                        final ItemStack stack = selector.getSelected();
                        if (!stack.func_190926_b()) {
                            ((GuiLabel)gui.get("guilabel1")).caption = "damage: " + stack.func_77952_i();
                            ((GuiLabel)gui.get("guilabel2")).caption = "nbt: " + (stack.func_77942_o() ? stack.func_77978_p().toString() : "null");
                        }
                        else {
                            ((GuiLabel)gui.get("guilabel1")).caption = "";
                            ((GuiLabel)gui.get("guilabel2")).caption = "";
                        }
                    }
                }
            }
        });
        registerGuiInfoHandler("Ore", new GuiInfoHandler() {
            @Override
            public InfoStack parseInfo(final SubGuiFullItemDialog gui, final int stackSize) {
                final String ore = ((GuiComboBox)gui.get("ore")).caption;
                if (!ore.equals("")) {
                    return new InfoOre(ore, stackSize);
                }
                return null;
            }
            
            @Override
            public void createControls(final SubGuiFullItemDialog gui, final InfoStack info) {
                final ArrayList<String> ores = new ArrayList<String>(Arrays.asList(OreDictionary.getOreNames()));
                final GuiComboBox ore = new GuiComboBox("ore", 0, 30, 144, ores);
                gui.controls.add(ore);
                gui.controls.add(new GuiTextfield("search", "", 0, 57, 144, 14));
                if (info instanceof InfoOre) {
                    ore.caption = ((InfoOre)info).ore;
                }
            }
            
            @Override
            public boolean canHandle(final InfoStack info) {
                return info instanceof InfoOre;
            }
            
            @Override
            public void onChanged(final SubGuiFullItemDialog gui, final GuiControlChangedEvent event) {
                if (event.source.is("search")) {
                    final String search = ((GuiTextfield)event.source).text;
                    final String[] oreNames = OreDictionary.getOreNames();
                    final ArrayList<String> ores = new ArrayList<String>();
                    for (int i = 0; i < oreNames.length; ++i) {
                        if (oreNames[i].toLowerCase().contains(search.toLowerCase())) {
                            ores.add(oreNames[i]);
                        }
                    }
                    final GuiComboBox comboBox = (GuiComboBox)gui.get("ore");
                    if (comboBox != null) {
                        comboBox.lines = ores;
                        if (!ores.contains(comboBox.caption)) {
                            if (ores.size() > 0) {
                                comboBox.caption = ores.get(0);
                            }
                            else {
                                comboBox.caption = "";
                            }
                        }
                    }
                }
            }
        });
        registerGuiInfoHandler("Material", new GuiInfoHandler() {
            @Override
            public InfoStack parseInfo(final SubGuiFullItemDialog gui, final int stackSize) {
                final ItemStack blockStack = ((GuiStackSelectorAll)gui.get("inv")).getSelected();
                if (blockStack != null) {
                    final Block block = Block.func_149634_a(blockStack.func_77973_b());
                    if (!(block instanceof BlockAir)) {
                        return new InfoMaterial(block.func_149688_o((IBlockState)null), stackSize);
                    }
                }
                return null;
            }
            
            @Override
            public void createControls(final SubGuiFullItemDialog gui, final InfoStack info) {
                final GuiStackSelectorAll selector = new GuiStackSelectorAll("inv", 0, 30, 122, null, new GuiStackSelectorAll.CreativeCollector(new GuiStackSelectorAll.GuiBlockSelector()));
                gui.controls.add(selector);
                if (info instanceof InfoMaterial) {
                    selector.setSelectedForce(info.getItemStack());
                }
            }
            
            @Override
            public boolean canHandle(final InfoStack info) {
                return info instanceof InfoMaterial;
            }
        });
        registerGuiInfoHandler("Fuel", new GuiInfoHandler() {
            @Override
            public InfoStack parseInfo(final SubGuiFullItemDialog gui, final int stackSize) {
                return new InfoFuel(stackSize);
            }
            
            @Override
            public void createControls(final SubGuiFullItemDialog gui, final InfoStack info) {
                gui.controls.add(new GuiLabel("Nothing to select", 5, 30));
            }
            
            @Override
            public boolean canHandle(final InfoStack info) {
                return info instanceof InfoFuel;
            }
        });
        registerGuiInfoHandler("Name", new GuiInfoHandler() {
            @Override
            public InfoStack parseInfo(final SubGuiFullItemDialog gui, final int stackSize) {
                return new InfoName(((GuiTextfield)gui.get("pattern")).text, stackSize);
            }
            
            @Override
            public void createControls(final SubGuiFullItemDialog gui, final InfoStack info) {
                gui.controls.add(new GuiTextfield("pattern", "", 0, 57, 144, 14));
            }
            
            @Override
            public boolean canHandle(final InfoStack info) {
                return info instanceof InfoName;
            }
        });
    }
}
