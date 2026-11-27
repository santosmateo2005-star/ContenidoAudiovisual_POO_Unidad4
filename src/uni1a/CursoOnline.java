
package uni1a;

public class CursoOnline extends ContenidoAudiovisual {

    private String instructor;
    private String areaConocimiento;
    private String nivel;
    private int numeroModulos;

    // Constructor para cursos nuevos.
    public CursoOnline(
            String titulo,
            int duracionEnMinutos,
            String genero,
            String instructor,
            String areaConocimiento,
            String nivel,
            int numeroModulos) {

        super(titulo, duracionEnMinutos, genero);

        setInstructor(instructor);
        setAreaConocimiento(areaConocimiento);
        setNivel(nivel);
        setNumeroModulos(numeroModulos);
    }

    // Constructor para recuperar cursos desde CSV.
    public CursoOnline(
            int id,
            String titulo,
            int duracionEnMinutos,
            String genero,
            String instructor,
            String areaConocimiento,
            String nivel,
            int numeroModulos) {

        super(id, titulo, duracionEnMinutos, genero);

        setInstructor(instructor);
        setAreaConocimiento(areaConocimiento);
        setNivel(nivel);
        setNumeroModulos(numeroModulos);
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public String getAreaConocimiento() {
        return areaConocimiento;
    }

    public void setAreaConocimiento(String areaConocimiento) {
        this.areaConocimiento = areaConocimiento;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public int getNumeroModulos() {
        return numeroModulos;
    }

    public void setNumeroModulos(int numeroModulos) {
        this.numeroModulos = numeroModulos;
    }

    public void mostrarContenido() {
        System.out.println(
                "Área de conocimiento: " + areaConocimiento);
        System.out.println("Nivel: " + nivel);
        System.out.println(
                "Número de módulos: " + numeroModulos);
    }

    public void actualizarModulos(int cantidad) {

        if (cantidad > 0) {
            numeroModulos = cantidad;
            System.out.println(
                    "Número de módulos actualizado correctamente.");
        } else {
            System.out.println(
                    "La cantidad debe ser mayor que cero.");
        }
    }

    @Override
    public void mostrarDetalles() {

        System.out.println(
                "\n----- INFORMACIÓN DEL CURSO ONLINE -----");

        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println(
                "Duración: " + getDuracionEnMinutos());
        System.out.println("Género: " + getGenero());
        System.out.println("Instructor: " + instructor);
        System.out.println(
                "Área de conocimiento: " + areaConocimiento);
        System.out.println("Nivel: " + nivel);
        System.out.println("Número de módulos: " + numeroModulos);
    }
}
