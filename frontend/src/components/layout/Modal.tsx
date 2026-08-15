import type { ReactNode } from 'react'

interface ModalProps {
  titulo: string
  show: boolean
  onClose: () => void
  children: ReactNode
  footer?: ReactNode
}

/**
 * Modal generico controlado por React (no depende del bundle JS de
 * Bootstrap, solo de sus clases CSS). Se usa para los formularios de
 * alta/edicion y para los dialogos de confirmacion de borrado en los
 * mantenimientos de Empresas, Sucursales y Generos.
 */
export default function Modal({ titulo, show, onClose, children, footer }: ModalProps) {
  if (!show) return null

  return (
    <>
      <div className="modal d-block" tabIndex={-1} role="dialog">
        <div className="modal-dialog modal-dialog-centered" role="document">
          <div className="modal-content">
            <div className="modal-header">
              <h5 className="modal-title">{titulo}</h5>
              <button type="button" className="btn-close" onClick={onClose} aria-label="Cerrar" />
            </div>
            <div className="modal-body">{children}</div>
            {footer && <div className="modal-footer">{footer}</div>}
          </div>
        </div>
      </div>
      <div className="modal-backdrop show" />
    </>
  )
}
