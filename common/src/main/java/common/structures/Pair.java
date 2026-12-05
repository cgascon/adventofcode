package common.structures;

import java.util.Objects;

public class Pair<P1,P2>
{
    private P1 left;
    private P2 right;

    public Pair(P1 left, P2 right)
    {
        this.left = left;
        this.right = right;
    }

    public P1 getLeft()
    {
        return left;
    }

    public P2 getRight()
    {
        return right;
    }

    public void setLeft(P1 left)
    {
        this.left = left;
    }

    public void setRight(P2 right)
    {
        this.right = right;
    }

    @Override
    public boolean equals(Object o)
    {
        if (o == null || getClass() != o.getClass()) return false;
        Pair<?, ?> pair = (Pair<?, ?>) o;
        return Objects.equals(left, pair.left) && Objects.equals(right, pair.right);
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(left, right);
    }
}
