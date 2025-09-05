import org.junit.platform.engine.support.hierarchical.Node;

import java.io.*;
import java.util.*;

public class Drevo23<T extends Comparable> implements Seznam<T>{

    private NodeTree<T> rootNode;

    public void add(T element) {
        if (rootNode == null) {
            rootNode = new NodeTree<>(element);
            return;
        }
        addition(rootNode, element);
    }

    void addition(NodeTree<T> node, T element) {
        if (node.getRightValue() == null) {
            if (element.compareTo(node.getLeftValue()) < 0 && node.getLeftSon() == null) {
                realocation(node, element);
            } else if (element.compareTo(node.getLeftValue()) < 0 && node.getLeftSon() != null) {
                addition(node.getLeftSon(), element);
            } else if (element.compareTo(node.getLeftValue()) > 0 && node.getRightSon() == null) {
                realocation(node, element);
            } else if (element.compareTo(node.getLeftValue()) > 0 && node.getRightSon() != null) {
                addition(node.getRightSon(), element);
            } else {
                throw new NoSuchElementException("Element already exists");
            }
        } else {
            if (element.compareTo(node.getLeftValue()) < 0 && node.getLeftSon() == null) {
                realocation(node, element);
            } else if (element.compareTo(node.getLeftValue()) < 0 && node.getLeftSon() != null) {
                addition(node.getLeftSon(), element);
            } else if (element.compareTo(node.getLeftValue()) > 0 && element.compareTo(node.getRightValue()) < 0 && node.getMiddleLeftSon() == null) {
                realocation(node, element);
            } else if (element.compareTo(node.getLeftValue()) > 0 && element.compareTo(node.getRightValue()) < 0 && node.getMiddleLeftSon() != null) {
                addition(node.getMiddleLeftSon(), element);
            } else if (element.compareTo(node.getRightValue()) > 0 && node.getRightSon() == null) {
                realocation(node, element);
            } else if (element.compareTo(node.getRightValue()) > 0 && node.getRightSon() != null) {
                addition(node.getRightSon(), element);
            } else {
                throw new NoSuchElementException("Element already exists");
            }
        }

        if (node.getMiddleValue() != null) {
            if (node.getFatherSon() == null) {
                NodeTree<T> tempLeftSon = node.getLeftSon();
                NodeTree<T> tempMiddleLeftSon = node.getMiddleLeftSon();
                NodeTree<T> tempMiddleRightSon = node.getMiddleRightSon();
                NodeTree<T> tempRightSon = node.getRightSon();

                node.setLeftSon(new NodeTree<T>(node.getLeftValue()));
                node.getLeftSon().setLeftSon(tempLeftSon);
                if (tempLeftSon != null) {
                    tempLeftSon.setFatherSon(node.getLeftSon());
                }
                node.getLeftSon().setRightSon(tempMiddleLeftSon);
                if (tempMiddleLeftSon != null) {
                    tempMiddleLeftSon.setFatherSon(node.getLeftSon());
                }
                node.getLeftSon().setFatherSon(node);

                node.setRightSon(new NodeTree<T>(node.getRightValue()));
                node.getRightSon().setLeftSon(tempMiddleRightSon);
                if (tempMiddleRightSon != null) {
                    tempMiddleRightSon.setFatherSon(node.getRightSon());
                }
                node.getRightSon().setRightSon(tempRightSon);
                if (tempRightSon != null) {
                    tempRightSon.setFatherSon(node.getRightSon());
                }
                node.getRightSon().setFatherSon(node);

                node.setLeftValue(node.getMiddleValue());
                node.setMiddleValue(null);
                node.setRightValue(null);
                node.setMiddleLeftSon(null);
                node.setMiddleRightSon(null);
            } else {
                NodeTree<T> tempFatherNode = node.getFatherSon();

                NodeTree<T> tempLeftSon = node.getLeftSon();
                NodeTree<T> tempMiddleLeftSon = node.getMiddleLeftSon();
                NodeTree<T> tempMiddleRightSon = node.getMiddleRightSon();
                NodeTree<T> tempRightSon = node.getRightSon();

                NodeTree<T> leftNewSon = new NodeTree<>(node.getLeftValue());
                NodeTree<T> rightNewSon = new NodeTree<>(node.getRightValue());

                leftNewSon.setLeftSon(tempLeftSon);
                if (tempLeftSon != null) {
                    tempLeftSon.setFatherSon(leftNewSon);
                }
                leftNewSon.setRightSon(tempMiddleLeftSon);
                if (tempMiddleLeftSon != null) {
                    tempMiddleLeftSon.setFatherSon(leftNewSon);
                }

                rightNewSon.setLeftSon(tempMiddleRightSon);
                if (tempMiddleRightSon != null) {
                    tempMiddleRightSon.setFatherSon(rightNewSon);
                }
                rightNewSon.setRightSon(tempRightSon);
                if (tempRightSon != null) {
                    tempRightSon.setFatherSon(rightNewSon);
                }

                if (tempFatherNode.getRightValue() == null) {
                    if (node.getMiddleValue().compareTo(tempFatherNode.getLeftValue()) < 0) {
                        tempFatherNode.setLeftSon(leftNewSon);
                        tempFatherNode.getLeftSon().setFatherSon(tempFatherNode);
                        tempFatherNode.setMiddleLeftSon(rightNewSon);
                        tempFatherNode.getMiddleLeftSon().setFatherSon(tempFatherNode);
                    } else {
                        tempFatherNode.setMiddleLeftSon(leftNewSon);
                        tempFatherNode.getMiddleLeftSon().setFatherSon(tempFatherNode);
                        tempFatherNode.setRightSon(rightNewSon);
                        tempFatherNode.getRightSon().setFatherSon(tempFatherNode);
                    }
                } else {
                    if (node.getMiddleValue().compareTo(tempFatherNode.getLeftValue()) < 0) {
                        tempFatherNode.setLeftSon(leftNewSon);
                        tempFatherNode.getLeftSon().setFatherSon(tempFatherNode);
                        tempFatherNode.setMiddleRightSon(tempFatherNode.getMiddleLeftSon());
                        tempFatherNode.setMiddleLeftSon(rightNewSon);
                        tempFatherNode.getMiddleLeftSon().setFatherSon(tempFatherNode);
                    } else if (node.getMiddleValue().compareTo(tempFatherNode.getLeftValue()) > 0 && node.getMiddleValue().compareTo(tempFatherNode.getRightValue()) < 0) {
                        tempFatherNode.setMiddleLeftSon(leftNewSon);
                        tempFatherNode.getMiddleLeftSon().setFatherSon(tempFatherNode);
                        tempFatherNode.setMiddleRightSon(rightNewSon);
                        tempFatherNode.getMiddleRightSon().setFatherSon(tempFatherNode);
                    } else {
                        tempFatherNode.setMiddleRightSon(leftNewSon);
                        tempFatherNode.getMiddleRightSon().setFatherSon(tempFatherNode);
                        tempFatherNode.setRightSon(rightNewSon);
                        tempFatherNode.getRightSon().setFatherSon(tempFatherNode);
                    }
                }
                realocation(tempFatherNode, node.getMiddleValue());
                node.setLeftValue(null);
                node.setMiddleValue(null);
                node.setRightValue(null);
            }
        }
    }

    void realocation(NodeTree<T> node, T element) {
        if (node.getRightValue() == null) {
            T holder = node.getLeftValue();
            if (element.compareTo(node.getLeftValue()) < 0) {
                node.setLeftValue(element);
                node.setRightValue(holder);
            } else if (element.compareTo(node.getLeftValue()) > 0) {
                node.setRightValue(element);
            }
        } else {
            T holderLeft = node.getLeftValue();
            T holderRight = node.getRightValue();
            if (element.compareTo(node.getLeftValue()) < 0) {
                node.setLeftValue(element);
                node.setMiddleValue(holderLeft);
                node.setRightValue(holderRight);
            } else if (element.compareTo(node.getLeftValue()) > 0 && element.compareTo(node.getRightValue()) < 0) {
                node.setLeftValue(holderLeft);
                node.setMiddleValue(element);
                node.setRightValue(holderRight);
            } else if (element.compareTo(node.getRightValue()) > 0) {
                node.setLeftValue(holderLeft);
                node.setMiddleValue(holderRight);
                node.setRightValue(element);
            }
        }
    }

    public T getFirst() {
        if (rootNode == null) {
            throw new NoSuchElementException("Structure is empty");
        }
        return rootNode.getLeftValue();
    }

    public int size() {
        return capacitor(rootNode);
    }

    public int depth() {
        return depther(rootNode, 0);
    }

    int depther(NodeTree<T> node, int depth) {
        if (node == null) {
            return depth;
        }
        return depther(node.getLeftSon(), depth+1);
    }

    public boolean isEmpty() {
        return rootNode == null;
    }

    T removable(T element) {
        if (!exists(element)) {
            throw new NoSuchElementException("Element doesn't exist");
        }
        ArrayList<T> everything = breadFirst();
        everything.remove(element);
        rootNode = null;
        for (int i = 0; i < everything.size(); i++) {
            add(everything.get(i));
        }
        return element;
    }

    ArrayList<T> breadFirst() {
        if (rootNode == null) {
            return null;
        }

        ArrayList<T> levelOrder = new ArrayList<>();
        Queue<NodeTree<T>> queue = new LinkedList<>();
        queue.add(rootNode);

        while (!queue.isEmpty()) {
            NodeTree<T> nodi = queue.remove();
            if (nodi == null) {
                continue;
            }
            if (nodi.getRightValue() == null) {
                levelOrder.add(nodi.getLeftValue());
                queue.add(nodi.getLeftSon());
                queue.add(nodi.getRightSon());
            } else {
                levelOrder.add(nodi.getLeftValue());
                levelOrder.add(nodi.getRightValue());
                queue.add(nodi.getLeftSon());
                queue.add(nodi.getMiddleLeftSon());
                queue.add(nodi.getRightSon());
            }
        }
        return levelOrder;
    }

    public T remove(T element) {
        return remover(rootNode, element);
    }

    T remover(NodeTree<T> node, T element) {
        if (node == null) {
            throw new NoSuchElementException("Element doesn't exist");
        }
        if (element.compareTo(node.getLeftValue()) < 0) {
            return remover(node.getLeftSon(), element);
        } else if (element.compareTo(node.getLeftValue()) > 0 && node.getRightValue() != null && element.compareTo(node.getRightValue()) < 0) {
            return remover(node.getMiddleLeftSon(), element);
        } else if (node.getRightValue() == null && element.compareTo(node.getLeftValue()) > 0 || node.getRightValue() != null && element.compareTo(node.getRightValue()) > 0) {
            return remover(node.getRightSon(), element);
        }

        if (node.getLeftSon() == null && node.getMiddleLeftSon() == null && node.getMiddleRightSon() == null && node.getRightSon() == null) {
            if (node.getRightValue() == null) {
                T holder = node.getLeftValue();
                if (node.getFatherSon() != null) {
                    NodeTree<T> fatherNode = node.getFatherSon();
                    if (fatherNode.getRightValue() == null) {
                        if (element.compareTo(fatherNode.getLeftSon().getLeftValue()) == 0) {
                            if (fatherNode.getRightSon().getRightValue() == null) {
                                node.setLeftValue(fatherNode.getLeftValue());
                                node.setRightValue(fatherNode.getRightSon().getLeftValue());
                                fatherNode.setLeftValue(null);
                                fatherNode.setRightSon(null);
                                pushingNode(fatherNode);
                                return holder;
                            } else {
                                node.setLeftValue(fatherNode.getLeftValue());
                                fatherNode.setLeftValue(fatherNode.getRightSon().getLeftValue());
                                fatherNode.getRightSon().setLeftValue(fatherNode.getRightSon().getRightValue());
                                fatherNode.getRightSon().setRightValue(null);
                                return holder;
                            }
                        } else {
                            if (fatherNode.getLeftSon().getRightValue() == null) {
                                node.setLeftValue(fatherNode.getLeftSon().getLeftValue());
                                node.setRightValue(fatherNode.getLeftValue());
                                fatherNode.setLeftSon(node);
                                fatherNode.setRightSon(null);
                                fatherNode.setLeftValue(null);
                                pushingNode(fatherNode);
                                return holder;
                            } else {
                                node.setLeftValue(fatherNode.getLeftValue());
                                fatherNode.setLeftValue(fatherNode.getLeftSon().getRightValue());
                                fatherNode.getLeftSon().setRightValue(null);
                                return holder;
                            }
                        }
                    } else {
                        if (element.compareTo(fatherNode.getLeftSon().getLeftValue()) == 0) {
                            if (fatherNode.getMiddleLeftSon().getRightValue() == null) {
                                node.setLeftValue(fatherNode.getLeftValue());
                                node.setRightValue(fatherNode.getMiddleLeftSon().getLeftValue());
                                fatherNode.setLeftValue(fatherNode.getRightValue());
                                fatherNode.setRightValue(null);
                                fatherNode.setMiddleLeftSon(null);
                                return holder;
                            } else {
                                node.setLeftValue(fatherNode.getLeftValue());
                                fatherNode.setLeftValue(fatherNode.getMiddleLeftSon().getLeftValue());
                                fatherNode.getMiddleLeftSon().setLeftValue(fatherNode.getMiddleLeftSon().getRightValue());
                                fatherNode.getMiddleLeftSon().setRightValue(null);
                                return holder;
                            }
                        } else if (element.compareTo(fatherNode.getMiddleLeftSon().getLeftValue()) == 0) {
                            if (fatherNode.getLeftSon().getRightValue() != null) {
                                node.setLeftValue(fatherNode.getLeftValue());
                                fatherNode.setLeftValue(fatherNode.getLeftSon().getRightValue());
                                fatherNode.getLeftSon().setRightValue(null);
                                return holder;
                            } else if (fatherNode.getRightSon().getRightValue() != null) {
                                node.setLeftValue(fatherNode.getRightValue());
                                fatherNode.setRightValue(fatherNode.getRightSon().getLeftValue());
                                fatherNode.getRightSon().setLeftValue(fatherNode.getRightSon().getRightValue());
                                fatherNode.getRightSon().setRightValue(null);
                                return holder;
                            } else {
                                fatherNode.getRightSon().setRightValue(fatherNode.getRightSon().getLeftValue());
                                fatherNode.getRightSon().setLeftValue(fatherNode.getRightValue());
                                fatherNode.setRightValue(null);
                                fatherNode.setMiddleLeftSon(null);
                                return holder;
                            }
                        } else {
                            if (fatherNode.getMiddleLeftSon().getRightValue() == null) {
                                node.setLeftValue(fatherNode.getMiddleLeftSon().getLeftValue());
                                node.setRightValue(fatherNode.getRightValue());
                                fatherNode.setRightValue(null);
                                fatherNode.setMiddleLeftSon(null);
                                return holder;
                            } else {
                                node.setLeftValue(fatherNode.getRightValue());
                                fatherNode.setRightValue(fatherNode.getMiddleLeftSon().getRightValue());
                                fatherNode.getMiddleLeftSon().setRightValue(null);
                                return holder;
                            }
                        }
                    }
                } else {
                    rootNode = null;
                    return holder;
                }
            } else {
                if (element.compareTo(node.getRightValue()) == 0) {
                    T holder = node.getRightValue();
                    node.setRightValue(null);
                    return holder;
                } else {
                    T holder = node.getLeftValue();
                    node.setLeftValue(node.getRightValue());
                    node.setRightValue(null);
                    return holder;
                }
            }
        } else {
            if (node.getRightValue() == null) {
                NodeTree<T> tempNode = node.getRightSon();
                T holder = node.getLeftValue();
                while (tempNode.getLeftSon() != null) {
                    tempNode = tempNode.getLeftSon();
                }
                if (tempNode.getRightValue() == null) {
                    T swapValue = tempNode.getLeftValue();
                    node.setLeftValue(swapValue);
                    tempNode.setLeftValue(holder);
                    return remover(node.getRightSon(), holder);
                } else {
                    T swapValue = tempNode.getLeftValue();
                    tempNode.setLeftValue(tempNode.getRightValue());
                    tempNode.setRightValue(null);
                    node.setLeftValue(swapValue);
                    return holder;
                }
            } else {
                if (element.compareTo(node.getLeftValue()) == 0) {
                    NodeTree<T> tempNode = node.getMiddleLeftSon();
                    T holder = node.getLeftValue();
                    while (tempNode.getLeftSon() != null) {
                        tempNode = tempNode.getLeftSon();
                    }
                    if (tempNode.getRightValue() == null) {
                        T swapValue = tempNode.getLeftValue();
                        node.setLeftValue(swapValue);
                        tempNode.setLeftValue(holder);
                        return remover(node.getMiddleLeftSon(), holder);
                    } else {
                        T swapValue = tempNode.getLeftValue();
                        tempNode.setLeftValue(tempNode.getRightValue());
                        tempNode.setRightValue(null);
                        node.setLeftValue(swapValue);
                        return holder;
                    }
                } else {
                    NodeTree<T> tempNode = node.getRightSon();
                    T holder = node.getRightValue();
                    while (tempNode.getLeftSon() != null) {
                        tempNode = tempNode.getLeftSon();
                    }
                    if (tempNode.getRightValue() == null) {
                        T swapValue = tempNode.getLeftValue();
                        node.setRightValue(swapValue);
                        tempNode.setLeftValue(holder);
                        return remover(node.getRightSon(), holder);
                    } else {
                        T swapValue = tempNode.getLeftValue();
                        tempNode.setLeftValue(tempNode.getRightValue());
                        tempNode.setRightValue(null);
                        node.setRightValue(swapValue);
                        return holder;
                    }
                }
            }
        }
    }

    public T removeFirst() {
        if (rootNode == null) {
            throw new NoSuchElementException("Structure is empty");
        }
        return remove(rootNode.getLeftValue());
    }
    void pushingNode(NodeTree<T> fatherNode) {
        NodeTree<T> grandFatherNode = fatherNode.getFatherSon();
        if (grandFatherNode == null) {
            fatherNode.getLeftSon().setFatherSon(null);
            rootNode = fatherNode.getLeftSon();
            return;
        }

        if (grandFatherNode.getRightValue() == null) {
            if (fatherNode.getLeftSon().getLeftValue().compareTo(grandFatherNode.getLeftValue()) < 0) {
                if (grandFatherNode.getRightSon().getRightValue() == null) {
                    fatherNode.setLeftValue(grandFatherNode.getLeftValue());
                    fatherNode.setRightValue(grandFatherNode.getRightSon().getLeftValue());
                    fatherNode.setMiddleLeftSon(grandFatherNode.getRightSon().getLeftSon());
                    fatherNode.setRightSon(grandFatherNode.getRightSon().getRightSon());
                    fatherNode.getMiddleLeftSon().setFatherSon(fatherNode);
                    fatherNode.getRightSon().setFatherSon(fatherNode);
                    grandFatherNode.setLeftValue(null);
                    grandFatherNode.setRightSon(null);
                    pushingNode(grandFatherNode);
                } else {
                    fatherNode.setLeftValue(grandFatherNode.getLeftValue());
                    fatherNode.setRightSon(grandFatherNode.getRightSon().getLeftSon());
                    fatherNode.getRightSon().setFatherSon(fatherNode);
                    grandFatherNode.setLeftValue(grandFatherNode.getRightSon().getLeftValue());
                    grandFatherNode.getRightSon().setLeftValue(grandFatherNode.getRightSon().getRightValue());
                    grandFatherNode.getRightSon().setRightValue(null);
                    grandFatherNode.getRightSon().setLeftSon(grandFatherNode.getRightSon().getMiddleLeftSon());
                    grandFatherNode.getRightSon().setMiddleLeftSon(null);
                }
            } else {
                if (grandFatherNode.getLeftSon().getRightValue() == null) {
                    fatherNode.setRightSon(fatherNode.getLeftSon());
                    fatherNode.setLeftSon(null);
                    fatherNode.setLeftValue(grandFatherNode.getLeftSon().getLeftValue());
                    fatherNode.setRightValue(grandFatherNode.getLeftValue());
                    fatherNode.setLeftSon(grandFatherNode.getLeftSon().getLeftSon());
                    fatherNode.setMiddleLeftSon(grandFatherNode.getLeftSon().getRightSon());
                    fatherNode.getLeftSon().setFatherSon(fatherNode);
                    fatherNode.getMiddleLeftSon().setFatherSon(fatherNode);
                    grandFatherNode.setLeftSon(fatherNode);
                    grandFatherNode.setMiddleLeftSon(null);
                    grandFatherNode.setRightSon(null);
                    grandFatherNode.setLeftValue(null);
                    pushingNode(grandFatherNode);
                } else {
                    fatherNode.setRightSon(fatherNode.getLeftSon());
                    fatherNode.setLeftSon(null);
                    fatherNode.setLeftValue(grandFatherNode.getLeftValue());
                    fatherNode.setLeftSon(grandFatherNode.getLeftSon().getRightSon());
                    fatherNode.getLeftSon().setFatherSon(fatherNode);
                    grandFatherNode.setLeftValue(grandFatherNode.getLeftSon().getRightValue());
                    grandFatherNode.getLeftSon().setRightValue(null);
                    grandFatherNode.getLeftSon().setRightSon(grandFatherNode.getLeftSon().getMiddleLeftSon());
                    grandFatherNode.getLeftSon().setMiddleLeftSon(null);
                }
            }
        } else {
            if (fatherNode.getLeftSon().getLeftValue().compareTo(grandFatherNode.getLeftValue()) < 0) {
                if (grandFatherNode.getMiddleLeftSon().getRightValue() == null) {
                    fatherNode.setLeftValue(grandFatherNode.getLeftValue());
                    fatherNode.setRightValue(grandFatherNode.getMiddleLeftSon().getLeftValue());
                    fatherNode.setMiddleLeftSon(grandFatherNode.getMiddleLeftSon().getLeftSon());
                    fatherNode.setRightSon(grandFatherNode.getMiddleLeftSon().getRightSon());
                    fatherNode.getMiddleLeftSon().setFatherSon(fatherNode);
                    fatherNode.getRightSon().setFatherSon(fatherNode);
                    grandFatherNode.setLeftValue(grandFatherNode.getRightValue());
                    grandFatherNode.setMiddleLeftSon(null);
                    grandFatherNode.setRightValue(null);
                } else {
                    fatherNode.setLeftValue(grandFatherNode.getLeftValue());
                    fatherNode.setRightSon(grandFatherNode.getMiddleLeftSon().getLeftSon());
                    fatherNode.getRightSon().setFatherSon(fatherNode);
                    grandFatherNode.setLeftValue(grandFatherNode.getMiddleLeftSon().getLeftValue());
                    grandFatherNode.getMiddleLeftSon().setLeftValue(grandFatherNode.getMiddleLeftSon().getRightValue());
                    grandFatherNode.getMiddleLeftSon().setRightValue(null);
                    grandFatherNode.getMiddleLeftSon().setLeftSon(grandFatherNode.getMiddleLeftSon().getMiddleLeftSon());
                    grandFatherNode.getMiddleLeftSon().setMiddleLeftSon(null);
                }
            } else if (fatherNode.getLeftSon().getLeftValue().compareTo(grandFatherNode.getLeftValue()) > 0 && fatherNode.getLeftSon().getLeftValue().compareTo(grandFatherNode.getRightValue()) < 0) {
                if (grandFatherNode.getLeftSon().getRightValue() != null) {
                    fatherNode.setLeftValue(grandFatherNode.getLeftValue());
                    fatherNode.setRightSon(fatherNode.getLeftSon());
                    fatherNode.setLeftSon(grandFatherNode.getLeftSon().getRightSon());
                    fatherNode.getLeftSon().setFatherSon(fatherNode);
                    grandFatherNode.setLeftValue(grandFatherNode.getLeftSon().getRightValue());
                    grandFatherNode.getLeftSon().setRightValue(null);
                    grandFatherNode.getLeftSon().setRightSon(grandFatherNode.getLeftSon().getMiddleLeftSon());
                    grandFatherNode.getLeftSon().setMiddleLeftSon(null);
                } else if (grandFatherNode.getRightSon().getRightValue() != null) {
                    fatherNode.setLeftValue(grandFatherNode.getRightValue());
                    fatherNode.setRightSon(grandFatherNode.getRightSon().getLeftSon());
                    fatherNode.getRightSon().setFatherSon(fatherNode);
                    grandFatherNode.setRightValue(grandFatherNode.getRightSon().getLeftValue());
                    grandFatherNode.getRightSon().setLeftValue(grandFatherNode.getRightSon().getRightValue());
                    grandFatherNode.getRightSon().setRightValue(null);
                    grandFatherNode.getRightSon().setLeftSon(grandFatherNode.getRightSon().getMiddleLeftSon());
                    grandFatherNode.getRightSon().setMiddleLeftSon(null);
                } else {
                    fatherNode.setLeftValue(grandFatherNode.getRightValue());
                    fatherNode.setRightValue(grandFatherNode.getRightSon().getLeftValue());
                    fatherNode.setMiddleLeftSon(grandFatherNode.getRightSon().getLeftSon());
                    fatherNode.setRightSon(grandFatherNode.getRightSon().getRightSon());
                    fatherNode.getMiddleLeftSon().setFatherSon(fatherNode);
                    fatherNode.getRightSon().setFatherSon(fatherNode);
                    grandFatherNode.setRightValue(null);
                    grandFatherNode.setRightSon(fatherNode);
                    grandFatherNode.setMiddleLeftSon(null);
                }
            } else {
                if (grandFatherNode.getMiddleLeftSon().getRightValue() == null) {
                    fatherNode.setLeftValue(grandFatherNode.getMiddleLeftSon().getLeftValue());
                    fatherNode.setRightValue(grandFatherNode.getRightValue());
                    fatherNode.setRightSon(fatherNode.getLeftSon());
                    fatherNode.setLeftSon(grandFatherNode.getMiddleLeftSon().getLeftSon());
                    fatherNode.setMiddleLeftSon(grandFatherNode.getMiddleLeftSon().getRightSon());
                    fatherNode.getLeftSon().setFatherSon(fatherNode);
                    fatherNode.getMiddleLeftSon().setFatherSon(fatherNode);
                    grandFatherNode.setMiddleLeftSon(null);
                    grandFatherNode.setRightValue(null);
                } else {
                    fatherNode.setLeftValue(grandFatherNode.getRightValue());
                    fatherNode.setRightSon(fatherNode.getLeftSon());
                    fatherNode.setLeftSon(grandFatherNode.getMiddleLeftSon().getRightSon());
                    fatherNode.getLeftSon().setFatherSon(fatherNode);
                    grandFatherNode.setRightValue(grandFatherNode.getMiddleLeftSon().getRightValue());
                    grandFatherNode.getMiddleLeftSon().setRightValue(null);
                    grandFatherNode.getMiddleLeftSon().setRightSon(grandFatherNode.getMiddleLeftSon().getMiddleLeftSon());
                    grandFatherNode.getMiddleLeftSon().setMiddleLeftSon(null);
                }

            }
        }


    }

    public boolean exists(T element) {
        return existage(rootNode, element);
    }

    boolean existage(NodeTree<T> node, T element) {
        if (node == null) {
            return false;
        }
        if (element.compareTo(node.getLeftValue()) == 0 || node.getRightValue() != null && element.compareTo(node.getRightValue()) == 0 || node.getMiddleValue() != null && element.compareTo(node.getMiddleValue()) == 0) {
            return true;
        }
        if (node.getRightValue() == null) {
            if (element.compareTo(node.getLeftValue()) < 0) {
                return existage(node.getLeftSon(), element);
            } else {
                return existage(node.getRightSon(), element);
            }
        } else {
            if (element.compareTo(node.getLeftValue()) < 0) {
                return existage(node.getLeftSon(), element);
            } else if (element.compareTo(node.getRightValue()) < 0) {
                return existage(node.getMiddleLeftSon(), element);
            } else {
                return existage(node.getRightSon(), element);
            }
        }
    }

    public T getAt(int index) {
        ArrayList<T> seznamVsega = asList();
        if (index < 0 || seznamVsega.size() <= index) {
            throw new NoSuchElementException("Out of bounds");
        }
        return seznamVsega.get(index);
    }

    public int capacity() {
        return capacitor(rootNode);
    }

    int capacitor(NodeTree<T> node) {
        if (node == null) {
            return 0;
        }
        if (node.getRightValue() != null) {
            return 2 + capacitor(node.getLeftSon()) + capacitor(node.getMiddleLeftSon()) + capacitor(node.getRightSon());
        } else {
            return 1 + capacitor(node.getLeftSon()) + capacitor(node.getMiddleLeftSon()) + capacitor(node.getRightSon());
        }
    }

    public boolean isTop(T element) {
        if (rootNode == null) {
            throw new NoSuchElementException();
        }
        return element.compareTo(rootNode.getLeftValue()) == 0;
    }

    public String typeOfSeznam() {
        return "23";
    }

    public void reset() {
        rootNode = null;
    }

    public int search(T element) {
        return searcher(rootNode, element, 0);
    }

    int searcher(NodeTree<T> node, T element, int tracker) {
        if (node == null) {
            return -1;
        }
        if (element.compareTo(node.getLeftValue()) == 0 || node.getRightValue() != null && element.compareTo(node.getRightValue()) == 0) {
            return tracker;
        }
        if (element.compareTo(node.getLeftValue()) < 0) {
            return searcher(node.getLeftSon(), element, tracker+1);
        } else if (element.compareTo(node.getLeftValue()) > 0 && node.getRightValue() != null && element.compareTo(node.getRightValue()) < 0) {
            return searcher(node.getMiddleLeftSon(), element, tracker+1);
        } else {
            return searcher(node.getRightSon(), element, tracker+1);
        }
    }

    public ArrayList<T> asList() {
        ArrayList<T> seznamVsega = new ArrayList<>();
        listFiller(rootNode, seznamVsega);
        return seznamVsega;
    }

    public void listFiller(NodeTree<T> node, ArrayList<T> seznamVsega) {
        if (node == null) {
            return;
        }
        seznamVsega.add(node.getLeftValue());
        if (node.getRightValue() != null) {
            seznamVsega.add(node.getRightValue());
        }
        listFiller(node.getLeftSon(), seznamVsega);
        listFiller(node.getMiddleLeftSon(), seznamVsega);
        listFiller(node.getRightSon(), seznamVsega);
    }

    public void print() {
        printer(rootNode, 0);
    }

    void printer(NodeTree<T> node, int level) {
        if (node == null) {
            return;
        }
        printer(node.getRightSon(), level+1);
        if (node.getRightValue() == null) {
            for (int i = 0; i < level; i++) {
                System.out.print("\t");
            }
            System.out.println(node.getLeftValue());
            printer(node.getLeftSon(), level+1);
        } else {
            for (int i = 0; i < level; i++) {
                System.out.print("\t");
            }
            System.out.println(node.getRightValue());
            printer(node.getMiddleLeftSon(), level+1);
            for (int i = 0; i < level; i++) {
                System.out.print("\t");
            }
            System.out.println(node.getLeftValue());
            printer(node.getLeftSon(), level+1);
        }
    }

    // NE VRAČA IDENTIČNE STRUKTURE ZNA ZAMENJAT VRSTNI RED
    // primer:
    //          10
    //      9       11 12
    // se zamenja s:
    //          11
    //      9 10    12
    public void save(OutputStream outputStream) throws IOException {
        ObjectOutputStream out = new ObjectOutputStream(outputStream);
        out.writeInt(size());
        ArrayList<T> podatki = breadFirst();
        for (int i = 0; i < size(); i++) {
            out.writeObject(podatki.get(i));
        }
    }

    public void restore(InputStream inputStream) throws IOException, ClassNotFoundException {
        ObjectInputStream in = new ObjectInputStream(inputStream);
        int count = in.readInt();
        reset();
        for (int i = 0; i < count; i++) {
            add((T) in.readObject());
        }
    }

}
