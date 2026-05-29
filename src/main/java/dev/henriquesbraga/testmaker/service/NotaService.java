package dev.henriquesbraga.testmaker.service;

import dev.henriquesbraga.testmaker.model.Nota;
import dev.henriquesbraga.testmaker.repository.NotaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NotaService {

	private final NotaRepository notaRepository;

	public NotaService(NotaRepository notaRepository) {
		this.notaRepository = notaRepository;
	}

	public List<Nota> listarTodas() {
		return notaRepository.findAll();
	}

	public Optional<Nota> buscarPorId(Long id) {
		return notaRepository.findById(id);
	}

	public Nota criar(Nota nota) {
		nota.setId(null);
		return notaRepository.save(nota);
	}

	public Optional<Nota> atualizar(Long id, Nota notaAtualizada) {
		return notaRepository.findById(id)
				.map(nota -> {
					nota.setTitulo(notaAtualizada.getTitulo());
					nota.setConteudo(notaAtualizada.getConteudo());
					return notaRepository.save(nota);
				});
	}

	public boolean deletar(Long id) {
		if (!notaRepository.existsById(id)) {
			return false;
		}

		notaRepository.deleteById(id);
		return true;
	}
}
