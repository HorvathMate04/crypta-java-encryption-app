package org.example.crypta.menu;

import java.util.ArrayList;
import java.util.List;

public class MenuItem {
    private final String id;
    private final String title;
    private Runnable action;
    private List<MenuItem> children = new ArrayList<>();
    private MenuItem parent;

    public MenuItem(String id, String title) {
        this.id = id;
        this.title = title;
    }

    public void addChild(MenuItem child) {
        child.parent = this;
        this.children.add(child);
    }

    public boolean hasChildren() {
        return this.children != null && !this.children.isEmpty();
    }

    public boolean hasAction() {
        return action != null;
    }

    public String getId() {
        return this.id;
    }
    public String getTitle() {
        return this.title;
    }

    public Runnable getAction() {
        return this.action;
    }

    public List<MenuItem> getChildren() {
        return this.children;
    }

    public MenuItem getParent() {
        return this.parent;
    }

    public void setAction(Runnable action) {
        this.action = action;
    }

    public void setParent(MenuItem parent) {
        this.parent = parent;
    }

    public void setChildren(List<MenuItem> children) {
        this.children = children;
    }
}
