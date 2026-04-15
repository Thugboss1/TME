// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.utils;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;

public class OldProfiler
{
    public String currentSection;
    public Stack<Section> sectionStack;
    public Map<String, Long> sectionTimeMap;
    public Map<String, Long> sectionCallCount;
    public List<String> sectionList;
    public boolean enabled;
    
    public OldProfiler() {
        this.currentSection = "";
        this.sectionStack = new Stack<Section>();
        this.sectionTimeMap = new HashMap<String, Long>();
        this.sectionCallCount = new HashMap<String, Long>();
        this.sectionList = new LinkedList<String>();
        this.enabled = true;
    }
    
    public void startSection(String name) {
        if (!this.enabled) {
            return;
        }
        name = name.replaceAll("\\.", ",");
        if (this.currentSection.length() > 0) {
            this.currentSection += ".";
        }
        this.currentSection += name;
        this.sectionStack.push(new Section(this.currentSection));
        if (!this.sectionList.contains(this.currentSection)) {
            this.sectionList.add(this.currentSection);
        }
        this.sectionTimeMap.putIfAbsent(this.currentSection, 0L);
        this.sectionCallCount.put(this.currentSection, this.sectionCallCount.getOrDefault(this.currentSection, 0L) + 1L);
    }
    
    public void endSection() {
        if (!this.enabled || this.sectionStack.isEmpty()) {
            return;
        }
        final Section current = this.sectionStack.pop();
        final long time = current.getTimeElapsed();
        final Long t = this.sectionTimeMap.get(current.name);
        this.sectionTimeMap.put(current.name, (t == null) ? time : (time + t));
        if (this.sectionStack.isEmpty()) {
            this.currentSection = "";
        }
        else {
            this.currentSection = this.sectionStack.peek().name;
        }
    }
    
    public void finish() {
        if (!this.enabled) {
            return;
        }
        final StringBuilder builder = new StringBuilder("\n");
        for (String s : this.sectionList) {
            final String section = s;
            int depth;
            for (depth = 0; s.contains("."); s = s.replaceFirst("\\.", ""), ++depth) {}
            final String name = section.contains(".") ? section.substring(section.lastIndexOf(".") + 1) : section;
            builder.append(this.indent(depth)).append(name).append(": ").append(this.sectionTimeMap.get(section) / 1000000.0).append("ms | ").append(this.sectionCallCount.get(section)).append(" Calls\n");
        }
        LogHelperBC.dev((Object)builder.toString());
        this.currentSection = "";
        this.sectionStack.clear();
        this.sectionTimeMap.clear();
        this.sectionCallCount.clear();
        this.sectionList.clear();
    }
    
    private String indent(final int depth) {
        final StringBuilder s = new StringBuilder();
        for (int i = 0; i < depth; ++i) {
            s.append("|  ");
        }
        return s.toString();
    }
    
    public void endStartSection(final String name) {
        this.endSection();
        this.startSection(name);
    }
    
    public static class Section
    {
        public String name;
        public long startTime;
        
        public Section(final String name) {
            this.name = name;
            this.startTime = System.nanoTime();
        }
        
        public long getTimeElapsed() {
            return System.nanoTime() - this.startTime;
        }
        
        @Override
        public int hashCode() {
            return this.name.hashCode();
        }
    }
}
