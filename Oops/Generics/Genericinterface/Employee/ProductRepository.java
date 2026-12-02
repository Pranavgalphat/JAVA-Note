package Oops.Generics.Genericinterface.Employee;

public class ProductRepository implements Repository<Product>{
    private Product pro;


    @Override
    public void save(Product data) {
        this.pro=data;
    }

    @Override
    public Product get() {
        return pro;
    }

    @Override
    public void updata(Product data) {
        pro=data;
    }
}
